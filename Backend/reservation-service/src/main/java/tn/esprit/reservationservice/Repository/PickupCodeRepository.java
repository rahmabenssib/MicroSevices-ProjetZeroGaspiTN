package tn.esprit.reservationservice.Repository;

import tn.esprit.reservationservice.Entity.PickupCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PickupCodeRepository
        extends JpaRepository<PickupCode, UUID> {

}