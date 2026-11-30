package com.awd.trustservice.model;

import com.awd.trustservice.model.enums.Badge;
import com.awd.trustservice.model.enums.TypeScore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "trust_scores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrustScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true)   // un score par utilisateur
    private String userId;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeScore type;

    @Min(0) @Max(100)
    private int score;

    @Enumerated(EnumType.STRING)
    private Badge badge;

    private int nbAvis;
    private double moyenne;
    private int retraitsHonores;
    private int retraitsPrevus;
    private int nbNoShow;
    private boolean verifie;

    private Instant updatedAt;
}
