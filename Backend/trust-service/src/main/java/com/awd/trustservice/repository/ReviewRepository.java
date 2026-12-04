package com.awd.trustservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.awd.trustservice.model.Review;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findBySellerId(String sellerId);

    boolean existsByReservationId(String reservationId);
}
