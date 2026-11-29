
package tn.esprit.reservationservice.Service;

import tn.esprit.reservationservice.Entity.ReservationSaga;
import tn.esprit.reservationservice.Enums.SagaStatus;
import tn.esprit.reservationservice.Enums.SagaStep;
import tn.esprit.reservationservice.Repository.ReservationSagaRepository;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ReservationSagaService {

    private final ReservationSagaRepository sagaRepository;

    public ReservationSagaService(ReservationSagaRepository sagaRepository) {
        this.sagaRepository = sagaRepository;
    }

    // Démarrer le suivi du Saga pour une réservation
    public ReservationSaga startSaga(UUID reservationId) {
        ReservationSaga saga = new ReservationSaga();

        saga.setReservationId(reservationId);
        saga.setStatus(SagaStatus.STARTED);
        saga.setCurrentStep(SagaStep.STOCK_LOCK);
        saga.setStartedAt(Instant.now());

        return sagaRepository.save(saga);
    }

    // Récupérer tous les Saga
    public List<ReservationSaga> getAllSagas() {
        return sagaRepository.findAll();
    }

    // Récupérer un Saga par son ID
    public Optional<ReservationSaga> getSagaById(UUID id) {
        return sagaRepository.findById(id);
    }

    // Modifier un Saga
    public ReservationSaga updateSaga(ReservationSaga saga) {
        return sagaRepository.save(saga);
    }

    // Marquer le Saga comme terminé
    public ReservationSaga completeSaga(ReservationSaga saga) {
        saga.setStatus(SagaStatus.COMPLETED);
        saga.setCurrentStep(SagaStep.COMPLETED);
        saga.setCompletedAt(Instant.now());

        return sagaRepository.save(saga);
    }

    // Marquer le Saga comme échoué
    public ReservationSaga failSaga(ReservationSaga saga, String errorMessage) {
        saga.setStatus(SagaStatus.FAILED);
        saga.setErrorMessage(errorMessage);
        saga.setCompletedAt(Instant.now());

        return sagaRepository.save(saga);
    }

    // Supprimer un Saga
    public void deleteSaga(UUID id) {
        sagaRepository.deleteById(id);
    }
}
