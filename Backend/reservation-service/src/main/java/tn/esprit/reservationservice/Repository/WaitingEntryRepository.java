package tn.esprit.reservationservice.Repository;

import tn.esprit.reservationservice.Entity.WaitingEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WaitingEntryRepository extends JpaRepository<WaitingEntry, UUID> {

}