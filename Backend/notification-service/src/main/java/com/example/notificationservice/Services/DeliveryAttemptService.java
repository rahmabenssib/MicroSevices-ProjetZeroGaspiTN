package com.example.notificationservice.Services;

import com.example.notificationservice.enums.DeliveryStatus;
import com.example.notificationservice.models.DeliveryAttempt;
import com.example.notificationservice.Repositories.DeliveryAttemptRepository;
import com.example.notificationservice.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeliveryAttemptService {

    private final DeliveryAttemptRepository repo;

    public DeliveryAttempt create(DeliveryAttempt incoming) {
        return repo.save(incoming);
    }

    public DeliveryAttempt findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Delivery attempt not found"));
    }

    public List<DeliveryAttempt> findByNotification(Long notificationId) {
        return repo.findByNotificationId(notificationId);
    }

    public List<DeliveryAttempt> findByNotificationAndStatus(Long notificationId, DeliveryStatus status) {
        return repo.findByNotificationIdAndStatus(notificationId, status);
    }

    public List<DeliveryAttempt> findByStatus(DeliveryStatus status) {
        return repo.findByStatus(status);
    }

    public DeliveryAttempt updateStatus(Long id, DeliveryStatus status) {
        DeliveryAttempt existing = findById(id);
        existing.setStatus(status);
        return repo.save(existing);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Delivery attempt not found");
        }
        repo.deleteById(id);
    }
}