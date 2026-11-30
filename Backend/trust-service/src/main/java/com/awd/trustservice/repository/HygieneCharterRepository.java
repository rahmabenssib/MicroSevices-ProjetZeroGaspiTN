package com.awd.trustservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.awd.trustservice.model.HygieneCharter;

import java.util.Optional;

@Repository
public interface HygieneCharterRepository extends MongoRepository<HygieneCharter, String> {

    Optional<HygieneCharter> findByVersion(String version);

    // Charte en vigueur = celle dont la date d'effet est la plus recente
    Optional<HygieneCharter> findFirstByOrderByDateEffetDesc();
}
