package com.example.notificationservice.Controllers;

import com.example.notificationservice.enums.DeliveryStatus;
import com.example.notificationservice.models.DeliveryAttempt;
import com.example.notificationservice.Services.DeliveryAttemptService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attempts")
@RequiredArgsConstructor
public class DeliveryAttemptController {

    private final DeliveryAttemptService service;

    @PostMapping
    public ResponseEntity<DeliveryAttempt> create(@Valid @RequestBody DeliveryAttempt incoming) {
        return ResponseEntity.ok(service.create(incoming));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeliveryAttempt> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("/notification/{notificationId}")
    public ResponseEntity<List<DeliveryAttempt>> findByNotification(@PathVariable Long notificationId) {
        return ResponseEntity.ok(service.findByNotification(notificationId));
    }

    @GetMapping("/notification/{notificationId}/status/{status}")
    public ResponseEntity<List<DeliveryAttempt>> findByNotificationAndStatus(
            @PathVariable Long notificationId,
            @PathVariable DeliveryStatus status) {
        return ResponseEntity.ok(service.findByNotificationAndStatus(notificationId, status));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<DeliveryAttempt>> findByStatus(@PathVariable DeliveryStatus status) {
        return ResponseEntity.ok(service.findByStatus(status));
    }

    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<DeliveryAttempt> updateStatus(
            @PathVariable Long id,
            @PathVariable DeliveryStatus status) {
        return ResponseEntity.ok(service.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}