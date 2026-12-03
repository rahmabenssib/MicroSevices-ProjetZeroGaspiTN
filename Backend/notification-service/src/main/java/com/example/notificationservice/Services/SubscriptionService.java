package com.example.notificationservice.Services;

import com.example.notificationservice.models.Subscription;
import com.example.notificationservice.Repositories.SubscriptionRepository;
import com.example.notificationservice.exception.ConflictException;
import com.example.notificationservice.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository repo;

    public Subscription create(Long userId, Long sellerId) {
        if (repo.existsByUserIdAndSellerId(userId, sellerId)) {
            throw new ConflictException("User already subscribed to this seller");
        }
        Subscription s = new Subscription();
        s.setUserId(userId);
        s.setSellerId(sellerId);
        return repo.save(s);
    }

    public List<Subscription> findByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public List<Subscription> findBySeller(Long sellerId) {
        return repo.findBySellerId(sellerId);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Subscription not found");
        }
        repo.deleteById(id);
    }
}