package com.awd.trustservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.awd.trustservice.model.ModerationCase;
import com.awd.trustservice.model.enums.StatutCase;

import java.util.List;

@Repository
public interface ModerationCaseRepository extends MongoRepository<ModerationCase, String> {

    List<ModerationCase> findByStatut(StatutCase statut);

    List<ModerationCase> findBySellerId(String sellerId);
}
