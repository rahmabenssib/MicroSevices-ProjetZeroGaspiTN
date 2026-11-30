package com.awd.trustservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.awd.trustservice.model.Review;
import com.awd.trustservice.service.ReviewService;

import java.util.List;

@RestController
@RequestMapping("/api/trust/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping
    public List<Review> getAll() {
        return reviewService.findAll();
    }

    @GetMapping("/{id}")
    public Review getById(@PathVariable String id) {
        return reviewService.findById(id);
    }

    @GetMapping("/seller/{sellerId}")
    public List<Review> getBySeller(@PathVariable String sellerId) {
        return reviewService.findBySeller(sellerId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Review create(@Valid @RequestBody Review review) {
        return reviewService.create(review);
    }

    @PutMapping("/{id}")
    public Review update(@PathVariable String id, @Valid @RequestBody Review review) {
        return reviewService.update(id, review);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        reviewService.delete(id);
    }
}
