package com.example.notificationservice.Services;

import com.example.notificationservice.enums.NotificationStatus;
import com.example.notificationservice.models.Notification;
import com.example.notificationservice.Repositories.NotificationRepository;
import com.example.notificationservice.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository repo;

    public Notification create(Notification incoming) {
        return repo.save(incoming);
    }

    public Notification findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Notification not found"));
    }

    public List<Notification> findByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public List<Notification> findByUserAndStatus(Long userId, NotificationStatus status) {
        return repo.findByUserIdAndStatus(userId, status);
    }

    public List<Notification> findByStatus(NotificationStatus status) {
        return repo.findByStatus(status);
    }

    public Notification updateStatus(Long id, NotificationStatus status) {
        Notification existing = findById(id);
        existing.setStatus(status);
        return repo.save(existing);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Notification not found");
        }
        repo.deleteById(id);
    }
}