
package tn.esprit.reservationservice.Controller;

import tn.esprit.reservationservice.Entity.Reservation;
import tn.esprit.reservationservice.Service.ReservationService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    // Injection du Service
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // CREATE : Ajouter une réservation
    @PostMapping
    public Reservation createReservation(@RequestBody Reservation reservation) {
        return reservationService.createReservation(reservation);
    }

    // READ : Récupérer toutes les réservations
    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    // READ : Récupérer une réservation par ID
    @GetMapping("/{id}")
    public Optional<Reservation> getReservationById(@PathVariable UUID id) {
        return reservationService.getReservationById(id);
    }

    // UPDATE : Modifier une réservation
    @PutMapping
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    // DELETE : Supprimer une réservation
    @DeleteMapping("/{id}")
    public void deleteReservation(@PathVariable UUID id) {
        reservationService.deleteReservation(id);
    }
}
