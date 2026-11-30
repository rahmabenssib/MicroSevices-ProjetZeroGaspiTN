package com.awd.trustservice.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import com.awd.trustservice.model.enums.Badge;
import com.awd.trustservice.model.enums.TypeScore;

import java.time.Instant;

@Document(collection = "trust_scores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrustScore {

    @Id
    private String id;

    @NotBlank
    @Indexed(unique = true)          // un score par utilisateur
    private String userId;

    @NotNull
    private TypeScore type;

    @Min(0) @Max(100)
    private int score;

    private Badge badge;

    private int nbAvis;
    private double moyenne;
    private int retraitsHonores;
    private int retraitsPrevus;
    private int nbNoShow;
    private boolean verifie;

    private Instant updatedAt;
}
