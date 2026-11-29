
package tn.esprit.reservationservice.Service;

import tn.esprit.reservationservice.Entity.Reservation;
import tn.esprit.reservationservice.Repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;

    // Injection du Repository
    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    // CREATE : Ajouter une réservation
    public Reservation createReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    // READ : Récupérer toutes les réservations
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    // READ : Récupérer une réservation par ID
    public Optional<Reservation> getReservationById(UUID id) {
        return reservationRepository.findById(id);
    }

    // UPDATE : Modifier une réservation
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    // DELETE : Supprimer une réservation
    public void deleteReservation(UUID id) {
        reservationRepository.deleteById(id);
    }
}
