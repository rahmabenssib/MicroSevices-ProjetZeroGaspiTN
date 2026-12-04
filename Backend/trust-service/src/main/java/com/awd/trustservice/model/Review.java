package com.awd.trustservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true)   // un seul avis par reservation
    private String reservationId;

    @NotBlank
    @Column(nullable = false)
    private String authorId;

    @NotBlank
    @Column(nullable = false)
    private String sellerId;

    @Min(1) @Max(5)
    private int note;

    @Column(length = 1000)
    private String commentaire;

    private Instant createdAt;
}
