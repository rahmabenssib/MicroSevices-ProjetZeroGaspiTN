package tn.zerogaspi.insight.service;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.Instant;
import tn.zerogaspi.insight.domain.SalesEventType;

/** Ligne d'historique saisie par le vendeur. Le vendeur vient de son identite, jamais du corps. */
public record SalesRecord(
        @NotNull Instant time,
        @NotNull SalesEventType eventType,
        @NotBlank @Size(max = 64) String offerId,
        @Size(max = 64) String category,
        @Min(1) @Max(10000) int quantity,
        @DecimalMin("0.0") @Digits(integer = 9, fraction = 3) BigDecimal amount,
        @PositiveOrZero Double weightKg) {
}
