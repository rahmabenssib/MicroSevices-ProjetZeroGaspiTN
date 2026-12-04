package com.awd.trustservice.model;

import com.awd.trustservice.model.enums.Motif;
import com.awd.trustservice.model.enums.StatutReport;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String reservationId;

    @NotBlank
    @Column(nullable = false)
    private String authorId;

    @NotBlank
    @Column(nullable = false)
    private String sellerId;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Motif motif;

    @Column(length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    private StatutReport statut;

    private Instant createdAt;
}
