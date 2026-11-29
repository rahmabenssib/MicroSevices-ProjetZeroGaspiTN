package tn.esprit.reservationservice.Entity;

import jakarta.persistence.*;
import tn.esprit.reservationservice.Enums.SagaStatus;
import tn.esprit.reservationservice.Enums.SagaStep;

import java.time.Instant;
import java.util.UUID;
@Entity
public class ReservationSaga {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private UUID reservationId;
    @Enumerated(EnumType.STRING)
    private SagaStatus status;
    @Enumerated(EnumType.STRING)
    private SagaStep currentStep;
    private Instant startedAt;
    private Instant completedAt;
    private String errorMessage;

    // Constructeur vide
    public ReservationSaga() {
    }

    // Constructeur avec tous les attributs
    public ReservationSaga(UUID id, UUID reservationId,
                           SagaStatus status, SagaStep currentStep,
                           Instant startedAt, Instant completedAt,
                           String errorMessage) {
        this.id = id;
        this.reservationId = reservationId;
        this.status = status;
        this.currentStep = currentStep;
        this.startedAt = startedAt;
        this.completedAt = completedAt;
        this.errorMessage = errorMessage;
    }



    public SagaStatus getStatus() {
        return status;
    }

    public void setStatus(SagaStatus status) {
        this.status = status;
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

    public SagaStep getCurrentStep() {
        return currentStep;
    }

    public void setCurrentStep(SagaStep currentStep) {
        this.currentStep = currentStep;
    }

    public Instant getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(Instant startedAt) {
        this.startedAt = startedAt;
    }

    public Instant getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(Instant completedAt) {
        this.completedAt = completedAt;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
