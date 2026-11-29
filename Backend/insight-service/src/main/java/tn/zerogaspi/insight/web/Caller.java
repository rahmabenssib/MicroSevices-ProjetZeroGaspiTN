package tn.zerogaspi.insight.web;

import java.util.Set;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * Identite transmise par l'API Gateway apres validation du JWT.
 * Contrat PROPOSE : en-tetes X-User-Id et X-User-Role.
 */
final class Caller {

    static final String USER_ID = "X-User-Id";
    static final String USER_ROLE = "X-User-Role";

    static final Set<String> MERCHANT = Set.of("MERCHANT");
    static final Set<String> SELLERS = Set.of("MERCHANT", "COOK");

    private Caller() {
    }

    static UUID require(String userId, String role, Set<String> allowed) {
        if (userId == null || role == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Utilisateur non connecte");
        }
        if (!allowed.contains(role)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Role non autorise");
        }
        try {
            return UUID.fromString(userId);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Identifiant utilisateur invalide");
        }
    }
}
