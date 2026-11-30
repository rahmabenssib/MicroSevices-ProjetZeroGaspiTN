package com.awd.trustservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.awd.trustservice.model.ModerationCase;
import com.awd.trustservice.model.enums.StatutCase;

import java.util.List;

@Repository
public interface ModerationCaseRepository extends JpaRepository<ModerationCase, Long> {

    List<ModerationCase> findByStatut(StatutCase statut);

    List<ModerationCase> findBySellerId(String sellerId);
}
