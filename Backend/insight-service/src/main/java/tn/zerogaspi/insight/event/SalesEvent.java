package tn.zerogaspi.insight.event;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/**
 * Contrat PROPOSE des evenements entrants (a valider avec catalog et reservation).
 * amount = montant total en DT ; weightKg = poids total (facultatif).
 */
public record SalesEvent(
        @NotNull Name eventName,
        @NotNull UUID sellerId,
        @NotBlank @Size(max = 64) String offerId,
        @Size(max = 64) String category,
        @Min(1) int quantity,
        @DecimalMin("0.0") BigDecimal amount,
        @PositiveOrZero Double weightKg,
        Instant occurredAt) {

    public enum Name {
        OfferPublished,
        PickupConfirmed,
        ReservationExpired
    }
}
