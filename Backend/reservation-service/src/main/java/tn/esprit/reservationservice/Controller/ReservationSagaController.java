
package tn.esprit.reservationservice.Controller;

import tn.esprit.reservationservice.Entity.ReservationSaga;
import tn.esprit.reservationservice.Service.ReservationSagaService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/reservation-sagas")
public class ReservationSagaController {

    private final ReservationSagaService sagaService;

    public ReservationSagaController(ReservationSagaService sagaService) {
        this.sagaService = sagaService;
    }

    // Démarrer un Saga
    @PostMapping("/start/{reservationId}")
    public ReservationSaga startSaga(@PathVariable UUID reservationId) {
        return sagaService.startSaga(reservationId);
    }

    // Afficher tous les Saga
    @GetMapping
    public List<ReservationSaga> getAllSagas() {
        return sagaService.getAllSagas();
    }

    // Afficher un Saga par ID
    @GetMapping("/{id}")
    public Optional<ReservationSaga> getSagaById(@PathVariable UUID id) {
        return sagaService.getSagaById(id);
    }

    // Modifier un Saga
    @PutMapping
    public ReservationSaga updateSaga(@RequestBody ReservationSaga saga) {
        return sagaService.updateSaga(saga);
    }

    // Supprimer un Saga
    @DeleteMapping("/{id}")
    public void deleteSaga(@PathVariable UUID id) {
        sagaService.deleteSaga(id);
    }

    // Terminer le Saga
    @PutMapping("/{id}/complete")
    public ReservationSaga completeSaga(@PathVariable UUID id) {
        ReservationSaga saga = sagaService.getSagaById(id)
                .orElseThrow(() -> new RuntimeException("Saga introuvable"));

        return sagaService.completeSaga(saga);
    }

    // Marquer le Saga comme échoué
    @PutMapping("/{id}/fail")
    public ReservationSaga failSaga(
            @PathVariable UUID id,
            @RequestParam String message) {

        ReservationSaga saga = sagaService.getSagaById(id)
                .orElseThrow(() -> new RuntimeException("Saga introuvable"));

        return sagaService.failSaga(saga, message);
    }
}
