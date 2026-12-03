package com.example.notificationservice.Controllers;

import com.example.notificationservice.enums.NotificationStatus;
import com.example.notificationservice.models.Notification;
import com.example.notificationservice.Services.NotificationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService service;

    @PostMapping
    public ResponseEntity<Notification> create(@Valid @RequestBody Notification incoming) {
        return ResponseEntity.ok(service.create(incoming));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Notification> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Notification>> findByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(service.findByUser(userId));
    }

    @GetMapping("/user/{userId}/status/{status}")
    public ResponseEntity<List<Notification>> findByUserAndStatus(
            @PathVariable Long userId,
            @PathVariable NotificationStatus status) {
        return ResponseEntity.ok(service.findByUserAndStatus(userId, status));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Notification>> findByStatus(@PathVariable NotificationStatus status) {
        return ResponseEntity.ok(service.findByStatus(status));
    }

    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<Notification> updateStatus(
            @PathVariable Long id,
            @PathVariable NotificationStatus status) {
        return ResponseEntity.ok(service.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}