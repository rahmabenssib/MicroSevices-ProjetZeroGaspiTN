package com.awd.trustservice.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    @Id
    private String id;

    @NotBlank
    @Indexed(unique = true)          // un seul avis par reservation
    private String reservationId;

    @NotBlank
    private String authorId;

    @NotBlank
    private String sellerId;

    @Min(1) @Max(5)
    private int note;

    private String commentaire;

    private Instant createdAt;
}
