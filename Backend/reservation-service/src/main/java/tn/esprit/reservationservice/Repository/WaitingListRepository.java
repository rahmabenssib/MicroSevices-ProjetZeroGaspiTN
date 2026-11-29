package tn.esprit.reservationservice.Repository;

import tn.esprit.reservationservice.Entity.WaitingList;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WaitingListRepository extends JpaRepository<WaitingList, UUID> {

}