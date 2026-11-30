package com.example.notificationservice.Repositories;

import com.example.notificationservice.models.DeliveryAttempt;
import com.example.notificationservice.enums.DeliveryStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DeliveryAttemptRepository extends JpaRepository<DeliveryAttempt, Long> {
    List<DeliveryAttempt> findByNotificationId(Long notificationId);
    List<DeliveryAttempt> findByNotificationIdAndStatus(Long notificationId, DeliveryStatus status);
    List<DeliveryAttempt> findByStatus(DeliveryStatus status);
}