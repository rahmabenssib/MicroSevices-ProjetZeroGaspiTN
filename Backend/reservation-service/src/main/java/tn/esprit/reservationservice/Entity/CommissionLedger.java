
package tn.esprit.reservationservice.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;


@Entity
public class CommissionLedger {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    // Identifiant unique de l'enregistrement
    private UUID id;

    // Identifiant de la réservation
    private UUID reservationId;

    // Identifiant du vendeur
    private UUID sellerId;

    // Montant total de la réservation
    private BigDecimal totalAmount;

    // Taux de commission appliqué (exemple : 10 %)
    private BigDecimal commissionRate;

    // Montant de la commission
    private BigDecimal commissionAmount;

    // Date de calcul de la commission
    private Instant calculatedAt;


    public CommissionLedger() {
    }

    public CommissionLedger(UUID id, UUID reservationId, UUID sellerId, BigDecimal totalAmount, BigDecimal commissionRate, BigDecimal commissionAmount, Instant calculatedAt) {
        this.id = id;
        this.reservationId = reservationId;
        this.sellerId = sellerId;
        this.totalAmount = totalAmount;
        this.commissionRate = commissionRate;
        this.commissionAmount = commissionAmount;
        this.calculatedAt = calculatedAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getReservationId() {
        return reservationId;
    }

    public void setReservationId(UUID reservationId) {
        this.reservationId = reservationId;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(BigDecimal commissionRate) {
        this.commissionRate = commissionRate;
    }

    public BigDecimal getCommissionAmount() {
        return commissionAmount;
    }

    public void setCommissionAmount(BigDecimal commissionAmount) {
        this.commissionAmount = commissionAmount;
    }

    public Instant getCalculatedAt() {
        return calculatedAt;
    }

    public void setCalculatedAt(Instant calculatedAt) {
        this.calculatedAt = calculatedAt;
    }
}
