package com.awd.trustservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.awd.trustservice.exception.BusinessException;
import com.awd.trustservice.exception.ResourceNotFoundException;
import com.awd.trustservice.model.Review;
import com.awd.trustservice.repository.ReviewRepository;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public List<Review> findAll() {
        return reviewRepository.findAll();
    }

    public Review findById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review", String.valueOf(id)));
    }

    public List<Review> findBySeller(String sellerId) {
        return reviewRepository.findBySellerId(sellerId);
    }

    public Review create(Review review) {
        if (reviewRepository.existsByReservationId(review.getReservationId())) {
            throw new BusinessException("Un avis existe deja pour la reservation " + review.getReservationId());
        }
        review.setId(null);
        review.setCreatedAt(Instant.now());
        return reviewRepository.save(review);
    }

    public Review update(Long id, Review data) {
        Review existing = findById(id);
        existing.setNote(data.getNote());
        existing.setCommentaire(data.getCommentaire());
        return reviewRepository.save(existing);
    }

    public void delete(Long id) {
        reviewRepository.delete(findById(id));
    }
}
