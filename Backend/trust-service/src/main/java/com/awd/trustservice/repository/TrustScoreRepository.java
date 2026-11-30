package com.awd.trustservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.awd.trustservice.model.TrustScore;

import java.util.Optional;

@Repository
public interface TrustScoreRepository extends MongoRepository<TrustScore, String> {

    Optional<TrustScore> findByUserId(String userId);

    boolean existsByUserId(String userId);
}
