package com.example.notificationservice.Repositories;

import com.example.notificationservice.models.Notification;
import com.example.notificationservice.enums.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserId(Long userId);
    List<Notification> findByUserIdAndStatus(Long userId, NotificationStatus status);
    List<Notification> findByStatus(NotificationStatus status);
}