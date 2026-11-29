package tn.esprit.reservationservice.Repository;

import tn.esprit.reservationservice.Entity.NoShowRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface NoShowRecordRepository extends JpaRepository<NoShowRecord, UUID> {

}