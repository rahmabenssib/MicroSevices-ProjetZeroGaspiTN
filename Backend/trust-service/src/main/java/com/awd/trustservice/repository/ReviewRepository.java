package com.awd.trustservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.awd.trustservice.model.Review;

import java.util.List;

@Repository
public interface ReviewRepository extends MongoRepository<Review, String> {

    List<Review> findBySellerId(String sellerId);

    boolean existsByReservationId(String reservationId);
}
