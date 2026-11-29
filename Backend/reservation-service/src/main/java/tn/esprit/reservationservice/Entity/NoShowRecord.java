package tn.esprit.reservationservice.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.Instant;
import java.util.UUID;
@Entity
public class NoShowRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    // Identifiant unique de l'incident
    private UUID id;

    // Identifiant de la réservation concernée
    private UUID reservationId;

    // Identifiant du client
    private UUID consumerId;

    // Date de constatation du No-Show
    private Instant recordedAt;

    // Indique si une pénalité a été appliquée
    private boolean penaltyApplied;

    // Motif de l'incident
    private String reason;

    // Constructeur vide
    public NoShowRecord() {
    }

    public NoShowRecord(UUID id, UUID reservationId, UUID consumerId, Instant recordedAt, boolean penaltyApplied, String reason) {
        this.id = id;
        this.reservationId = reservationId;
        this.consumerId = consumerId;
        this.recordedAt = recordedAt;
        this.penaltyApplied = penaltyApplied;
        this.reason = reason;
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

    public UUID getConsumerId() {
        return consumerId;
    }

    public void setConsumerId(UUID consumerId) {
        this.consumerId = consumerId;
    }

    public Instant getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(Instant recordedAt) {
        this.recordedAt = recordedAt;
    }

    public boolean isPenaltyApplied() {
        return penaltyApplied;
    }

    public void setPenaltyApplied(boolean penaltyApplied) {
        this.penaltyApplied = penaltyApplied;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
