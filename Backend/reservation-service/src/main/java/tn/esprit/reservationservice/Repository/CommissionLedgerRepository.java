package tn.esprit.reservationservice.Repository;

import tn.esprit.reservationservice.Entity.CommissionLedger;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CommissionLedgerRepository extends JpaRepository<CommissionLedger, UUID> {

}