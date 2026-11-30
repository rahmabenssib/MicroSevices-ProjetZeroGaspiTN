package com.example.notificationservice.Repositories;

import com.example.notificationservice.models.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
    List<Subscription> findByUserId(Long userId);
    List<Subscription> findBySellerId(Long sellerId);
    boolean existsByUserIdAndSellerId(Long userId, Long sellerId);
}