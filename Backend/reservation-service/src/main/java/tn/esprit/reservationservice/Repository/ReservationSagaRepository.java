package tn.esprit.reservationservice.Repository;

import tn.esprit.reservationservice.Entity.ReservationSaga;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReservationSagaRepository
        extends JpaRepository<ReservationSaga, UUID> {

}