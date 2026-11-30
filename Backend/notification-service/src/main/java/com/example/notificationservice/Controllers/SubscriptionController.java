package com.example.notificationservice.Controllers;

import com.example.notificationservice.models.Subscription;
import com.example.notificationservice.Services.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService service;

    @PostMapping
    public ResponseEntity<Subscription> create(
            @RequestParam Long userId,
            @RequestParam Long sellerId) {
        return ResponseEntity.ok(service.create(userId, sellerId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Subscription>> findByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(service.findByUser(userId));
    }

    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<List<Subscription>> findBySeller(@PathVariable Long sellerId) {
        return ResponseEntity.ok(service.findBySeller(sellerId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}