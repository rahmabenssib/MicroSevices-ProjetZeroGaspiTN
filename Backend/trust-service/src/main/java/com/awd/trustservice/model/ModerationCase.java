package com.awd.trustservice.model;

import com.awd.trustservice.model.enums.Decision;
import com.awd.trustservice.model.enums.Priorite;
import com.awd.trustservice.model.enums.StatutCase;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "moderation_cases")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ModerationCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "moderation_case_reports", joinColumns = @JoinColumn(name = "case_id"))
    @Column(name = "report_id")
    private List<String> reportIds = new ArrayList<>();

    @NotBlank
    @Column(nullable = false)
    private String sellerId;

    @Enumerated(EnumType.STRING)
    private Priorite priorite;

    @Enumerated(EnumType.STRING)
    private StatutCase statut;

    @Enumerated(EnumType.STRING)
    private Decision decision;

    private String adminId;

    @Column(length = 1000)
    private String commentaireAdmin;

    private Instant closedAt;
}
