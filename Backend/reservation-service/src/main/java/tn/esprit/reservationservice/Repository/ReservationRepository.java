package tn.esprit.reservationservice.Repository;

import tn.esprit.reservationservice.Entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReservationRepository
        extends JpaRepository<Reservation, UUID> {

}