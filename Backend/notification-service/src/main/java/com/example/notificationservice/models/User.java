package com.example.notificationservice.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    private Long id; // Matches identity-service User.id (Long)

    @Column(nullable = false, unique = true)
    private String email;

    private String displayName;

    // No password, no roles — this is a minimal read model
}