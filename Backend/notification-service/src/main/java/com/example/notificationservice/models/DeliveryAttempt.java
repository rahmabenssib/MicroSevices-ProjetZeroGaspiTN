package com.example.notificationservice.models;

import com.example.notificationservice.enums.Channel;
import com.example.notificationservice.enums.DeliveryStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "delivery_attempts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "notificationId is required")
    @Column(nullable = false)
    private Long notificationId;

    @NotNull(message = "channel is required")

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Channel channel;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DeliveryStatus status;

    @Column(nullable = false)
    private Integer attemptNo;

    private String errorCode;

    private Instant attemptedAt;

    @PrePersist
    public void prePersist() {
        if (attemptedAt == null) {
            attemptedAt = Instant.now();
        }
        if (attemptNo == null) {
            attemptNo = 1;
        }
        if (status == null) {
            status = DeliveryStatus.SENT;
        }
    }
}