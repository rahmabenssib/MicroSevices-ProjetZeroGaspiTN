# insight-service (MS5) - ZeroGaspi TN

Prévision des invendus, prix suggéré, rappel de publication à 18 h et bilan d'impact.
Diagrammes : dossier [Diagram](Diagram).

| | |
|---|---|
| Dossier | `Backend/insight-service` |
| Technologies | Spring Boot 4.2.0, Java 21, Maven Wrapper, Swagger (springdoc 3.2.1) |
| Base de données | MySQL (XAMPP), base `zerogaspi_insight` créée automatiquement |
| Port | **8085** |

Le dossier UML prévoyait TimescaleDB ; pour l'intégration, l'équipe utilise MySQL (XAMPP) sans Docker. Pas d'Eureka ni de frontend propre à ce service.

## Démarrage

1. Démarrer **MySQL** dans le panneau XAMPP (utilisateur `root`, sans mot de passe, comme les autres services).
2. Depuis la racine du projet (PowerShell) :

```powershell
./Backend/insight-service/mvnw.cmd -f Backend/insight-service/pom.xml clean package
```

```powershell
java -jar Backend/insight-service/target/insight-service-0.1.0-SNAPSHOT.jar --spring.profiles.active=dev
```

On peut aussi lancer `InsightServiceApplication` depuis IntelliJ (profil `dev` facultatif).

| Adresse | Contenu |
|---|---|
| http://localhost:8085/swagger-ui.html | Swagger UI (tester l'API) |
| http://localhost:8085/v3/api-docs | description OpenAPI (JSON) |
| http://localhost:8085/actuator/health | état du service |

Les tables (`sales_history`, `forecast`, `price_suggestion`, `impact_snapshot`, `reminder_setting`) sont créées par Hibernate (`ddl-auto=update`).

## Configuration

Fichier : `Backend/insight-service/src/main/resources/application.properties`.

- Le service n'écoute que sur `127.0.0.1` (il fait confiance aux en-têtes `X-User-*`). Pour l'appeler depuis une autre machine, modifier `server.address`.
- Le profil `dev` (`application-dev.properties`) active `POST /api/v1/insights/events`. Sans ce profil, l'URL répond 404.
- Les règles métier (`insight.*`) sont réglables dans le même fichier.

## Swagger

Les champs `X-User-Id` et `X-User-Role` sont pré-remplis : cliquer sur « Try it out » puis « Execute ».
Exemple d'identité : `11111111-1111-1111-1111-111111111111` / `MERCHANT`.

## API

Préfixe `/api/v1/insights`. Identité attendue dans les en-têtes `X-User-Id` (UUID) et `X-User-Role`.

| Méthode et chemin | Rôles | Rôle de l'endpoint |
|---|---|---|
| `GET /forecast?date=2026-11-29` | MERCHANT | invendus attendus (date facultative) |
| `GET /price-suggestion?basePrice=12&stock=5&hour=18` | MERCHANT, COOK | prix suggéré (heure facultative) |
| `GET /impact?period=2026-11` | MERCHANT, COOK | paniers, kilos, dinars (mois facultatif) |
| `GET /reminder-settings` | MERCHANT | réglage du rappel |
| `PUT /reminder-settings` `{"time":"18:00","enabled":true}` | MERCHANT | modifier le rappel |
| `GET /sales?page=0&size=10` | MERCHANT, COOK | liste des ventes, de la plus récente à la plus ancienne |
| `GET /sales/{id}` | MERCHANT, COOK | une vente |
| `POST /sales` | MERCHANT, COOK | créer une vente |
| `PUT /sales/{id}` | MERCHANT, COOK | modifier une vente |
| `DELETE /sales/{id}` | MERCHANT, COOK | supprimer une vente |
| `POST /events` | aucun (profil dev) | simule le broker |

Codes : 200, 201 (création), 204 (suppression), 400, 401, 403, 404.

## CRUD de l'historique des ventes

Corps de `POST` et `PUT /sales` :

```json
{
  "time": "2026-11-29T17:00:00Z",
  "eventType": "SOLD",
  "offerId": "offer-1",
  "category": "boulangerie",
  "quantity": 2,
  "amount": 8.000,
  "weightKg": 2.4
}
```

`time`, `eventType` (`PUBLISHED`, `SOLD`, `EXPIRED`), `offerId` et `quantity` sont obligatoires. Montants en DT avec 3 décimales. Chaque vendeur ne voit et ne modifie que ses lignes (sinon 404).

C'est un **ajout par rapport au dossier UML**, où l'historique n'est alimenté que par les événements. Un vendeur peut ainsi modifier sa prévision et son bilan d'impact ; les lignes saisies à la main ne sont pas distinguées de celles reçues par événement.

## Événements

Exemple pour `POST /events` (profil dev) :

```json
{
  "eventName": "PickupConfirmed",
  "sellerId": "11111111-1111-1111-1111-111111111111",
  "offerId": "offer-1",
  "category": "boulangerie",
  "quantity": 2,
  "amount": 8.000,
  "weightKg": 2.4,
  "occurredAt": "2026-11-29T17:00:00Z"
}
```

| Événement reçu | Type enregistré |
|---|---|
| OfferPublished | PUBLISHED |
| PickupConfirmed | SOLD |
| ReservationExpired | EXPIRED |

Événement émis : `PublishReminderDue { sellerId, expectedUnsold, dueAt }` (pour l'instant écrit dans les logs).

## Règles de calcul (propositions)

- **Prévision** : moyenne pondérée (4, 3, 2, 1) des invendus (publiés - vendus) des 4 mêmes jours de semaine précédents. Les jours sans publication sont ignorés.
- **Prix suggéré** : remise de 50 % ; +10 % dès 18 h ou +20 % dès 20 h ; +5 % dès 5 paniers ou +10 % dès 10 ; +5 % s'il reste habituellement moins de 25 % des ventes après cette heure. Remise bornée entre 30 % et 70 %, prix arrondi à 0,500 DT quand l'arrondi reste dans ces bornes.
- **Impact** : somme des ventes du mois. Sans poids dans l'événement : 1 kg par panier.
- **Rappel** : vérifié chaque minute, envoyé une fois par jour dans les 15 minutes suivant l'heure choisie, seulement si des invendus sont prévus. Fuseau Africa/Tunis.

## Reste à faire pour l'intégration

1. **Broker** (RabbitMQ ou Kafka) : non configuré. À brancher : un consommateur qui appelle `SalesHistoryService.record` et une implémentation de `ReminderPublisher`.
2. **Sécurité** : le service fait confiance aux en-têtes `X-User-*`. La Gateway devra valider le JWT, supprimer les en-têtes envoyés par le client puis ajouter les siens.
3. **Contrats d'événements** : les champs ci-dessus sont à valider avec catalog et reservation.

## Limites connues

- Pas de déduplication des événements reçus deux fois.
- Une seule instance prévue (le planificateur n'a pas de verrou partagé).

## Tests

16 tests (calculs, rappel, contrôle d'accès, CRUD), lancés par `mvnw clean package`. Ils n'ont pas besoin de MySQL.
