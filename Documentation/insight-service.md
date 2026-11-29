# insight-service (MS5) - ZeroGaspi TN

Prévision des invendus, prix suggéré, rappel de publication à 18 h et bilan d'impact.
Base privée : TimescaleDB. Diagrammes : dossier [Diagram](Diagram).

## Organisation

| Dossier | Contenu |
|---|---|
| `Backend/insight-service` | Spring Boot 4.1.1, Java 21, Maven Wrapper, docker-compose de la base |
| `Backend/eureka-server` | serveur Eureka (commun aux six services), Spring Cloud 2025.1.5 |
| `Frontend/insight-service` | Angular 21 |
| `Documentation` | ce document, diagrammes Mermaid, présentation |

## Ports

| Composant | Port | Statut |
|---|---|---|
| **insight-service (API)** | **8085** | configuré |
| **TimescaleDB (insight)** | **5435** (5432 dans le conteneur) | configuré |
| **Frontend insight (Angular)** | **4205** | configuré |
| API Gateway | 8080 | proposé |
| identity-service | 8081 | proposé |
| catalog-service | 8082 | proposé |
| reservation-service | 8083 | proposé |
| trust-service | 8084 | proposé |
| notification-service | 8086 | proposé |
| **Eureka Server** | **8761** | configuré |
| Config Server | 8888 | proposé (port habituel) |

Les ports « proposés » sont à valider avec l'équipe ; rien n'y est installé.

## Démarrage (PowerShell, depuis la racine du projet)

Docker Desktop doit être lancé.

```powershell
docker compose -f Backend/insight-service/docker-compose.yml up -d --wait
```

```powershell
./Backend/eureka-server/mvnw.cmd -f Backend/eureka-server/pom.xml clean package
```

```powershell
./Backend/insight-service/mvnw.cmd -f Backend/insight-service/pom.xml clean package
```

Dans un terminal à part, Eureka :

```powershell
java -jar Backend/eureka-server/target/eureka-server-0.1.0-SNAPSHOT.jar
```

Puis, dans un autre terminal, insight-service :

```powershell
java -jar Backend/insight-service/target/insight-service-0.1.0-SNAPSHOT.jar --spring.profiles.active=dev
```

Dans un dernier terminal (la première fois, lancer `npm --prefix Frontend/insight-service install` si `node_modules` est absent) :

```powershell
npm --prefix Frontend/insight-service start
```

Puis ouvrir http://localhost:4205 et cliquer sur « Générer des données de démonstration ».
| Adresse | Contenu |
|---|---|
| http://localhost:8085/swagger-ui.html | Swagger UI (tester l'API) |
| http://localhost:8085/v3/api-docs | description OpenAPI (JSON) |
| http://localhost:8761 | tableau de bord Eureka |
| http://localhost:8085/actuator/health | état du service |

## Eureka

insight-service s'enregistre sous le nom `INSIGHT-SERVICE` (comptez environ 30 secondes). La future Gateway pourra le joindre avec `lb://insight-service`. Il démarre même si Eureka est arrêté.

Pour ajouter un autre microservice : dépendance `spring-cloud-starter-netflix-eureka-client`, un `spring.application.name`, et `eureka.client.service-url.defaultZone: http://localhost:8761/eureka/`.

Spring Cloud 2025.1.5 est construit pour Spring Boot 4.0 ; avec Boot 4.1.1, le démarrage et l'enregistrement ont été vérifiés, mais cette combinaison n'est pas celle d'origine.

## Swagger

Les champs `X-User-Id` et `X-User-Role` sont pré-remplis : cliquer sur « Try it out » puis « Execute ». Pour le désactiver en production : `springdoc.api-docs.enabled=false` et `springdoc.swagger-ui.enabled=false`.

## Configuration

Fichier : `Backend/insight-service/src/main/resources/application.yml`.

| Variable d'environnement | Défaut |
|---|---|
| `INSIGHT_PORT` | 8085 |
| `INSIGHT_ADDRESS` | 127.0.0.1 |
| `INSIGHT_DB_HOST` | localhost |
| `INSIGHT_DB_PORT` | 5435 |
| `INSIGHT_DB_USER` | insight |
| `INSIGHT_DB_PASSWORD` | insight_dev (développement uniquement) |
| `EUREKA_URL` | http://localhost:8761/eureka/ |
| `EUREKA_ENABLED` | true |
| `INSIGHT_ADVERTISED_IP` | 127.0.0.1 |
| `EUREKA_PORT`, `EUREKA_ADDRESS` (serveur Eureka) | 8761, 127.0.0.1 |

Le profil `dev` active `POST /api/v1/insights/events`. Sans ce profil, l'URL répond 404.

## API

Préfixe `/api/v1/insights`. Identité attendue dans les en-têtes `X-User-Id` (UUID) et `X-User-Role`.

| Méthode et chemin | Rôles | Rôle de l'endpoint |
|---|---|---|
| `GET /forecast?date=2026-11-29` | MERCHANT | invendus attendus (date facultative) |
| `GET /price-suggestion?basePrice=12&stock=5&hour=18` | MERCHANT, COOK | prix suggéré (heure facultative) |
| `GET /impact?period=2026-11` | MERCHANT, COOK | paniers, kilos, dinars (mois facultatif) |
| `GET /reminder-settings` | MERCHANT | réglage du rappel |
| `PUT /reminder-settings` `{"time":"18:00","enabled":true}` | MERCHANT | modifier le rappel |
| `POST /events` | aucun (dev) | simule le broker |
| `GET /sales?page=0&size=10` | MERCHANT, COOK | liste des ventes, de la plus récente à la plus ancienne |
| `GET /sales/{id}` | MERCHANT, COOK | une vente |
| `POST /sales` | MERCHANT, COOK | créer une vente |
| `PUT /sales/{id}` | MERCHANT, COOK | remplacer une vente |
| `DELETE /sales/{id}` | MERCHANT, COOK | supprimer une vente |

Codes : 200, 201 (création), 204 (suppression), 400, 401, 403, 404.

## CRUD de l'historique des ventes

Écran : http://localhost:4205, section « Historique des ventes » sous les quatre cartes (Ajouter une vente, Modifier, Supprimer puis Confirmer).

Corps de `POST` et `PUT` :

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

`time`, `eventType`, `offerId` et `quantity` sont obligatoires. Chaque vendeur ne voit et ne modifie que ses lignes (sinon 404).

C'est un **ajout par rapport au dossier UML**, où l'historique n'est alimenté que par les événements. Un vendeur peut ainsi modifier sa prévision et son bilan d'impact ; les lignes saisies à la main ne sont pas distinguées de celles reçues par événement.

Exemple d'événement :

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

Événement émis : `PublishReminderDue { sellerId, expectedUnsold, dueAt }`.

## Règles de calcul (propositions)

- **Prévision** : moyenne pondérée (4, 3, 2, 1) des invendus (publiés - vendus) des 4 mêmes jours de semaine précédents. Les jours sans publication sont ignorés.
- **Prix suggéré** : remise de 50 % ; +10 % dès 18 h ou +20 % dès 20 h ; +5 % dès 5 paniers ou +10 % dès 10 ; +5 % s'il reste habituellement moins de 25 % des ventes après cette heure. Remise bornée entre 30 % et 70 %, prix arrondi à 0,500 DT quand l'arrondi reste dans ces bornes.
- **Impact** : somme des ventes du mois. Sans poids dans l'événement : 1 kg par panier.
- **Rappel** : vérifié chaque minute, envoyé une fois par jour dans les 15 minutes suivant l'heure choisie, seulement si des invendus sont prévus. Fuseau Africa/Tunis.

## À décider avec l'équipe avant l'intégration

1. **Broker** (RabbitMQ ou Kafka) : non configuré. À brancher : un consommateur qui appelle `SalesHistoryService.record` et une implémentation de `ReminderPublisher` (la version actuelle écrit seulement dans les logs).
2. **Sécurité** : le service fait confiance aux en-têtes `X-User-*`. La Gateway devra valider le JWT, supprimer les en-têtes envoyés par le client puis ajouter les siens. Ne pas exposer le port 8085.
3. **Contrats d'événements** : les champs ci-dessus sont à valider avec catalog et reservation.
4. **Config Server** : non configuré.
5. **Eureka** : un seul serveur pour toute l'équipe (celui de `Backend/eureka-server` ou un autre, pas les deux). Il n'a pas d'authentification.

## Limites connues

- Pas de déduplication des événements reçus deux fois.
- Une seule instance prévue (le planificateur n'a pas de verrou partagé).
- Pas de Dockerfile pour l'application ; seul le conteneur de la base est fourni.
- Interface en français seulement (l'arabe reste à ajouter).
- En production, l'interface n'envoie pas d'identité : la connexion (JWT) reste à intégrer.

## Tests

- Backend : 16 tests (calculs, rappel, contrôle d'accès, CRUD) via `mvnw clean package`.
- Frontend : 2 tests via `npm --prefix Frontend/insight-service test -- --watch=false`.
