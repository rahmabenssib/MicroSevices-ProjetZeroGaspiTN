package com.example.notificationservice.models;

import jakarta.persistence.*;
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
    private Long userId;

    private boolean push;
    private boolean sms;
    private boolean email;

    private String language;

    private LocalTime quietStart;
    private LocalTime quietEnd;
}