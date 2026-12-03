package com.example.notificationservice.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "channel_preferences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChannelPreference {

    @Id
    @NotNull(message = "userId is required")
    private Long userId;

    // Optional in requests: a missing channel is treated as disabled (false)
    @Column(nullable = false)
    private Boolean push;

    @Column(nullable = false)
    private Boolean sms;

    @Column(nullable = false)
    private Boolean email;

    private String language;

    private LocalTime quietStart;
    private LocalTime quietEnd;
}