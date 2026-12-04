package com.awd.trustservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "hygiene_charters")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HygieneCharter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String version;

    @NotEmpty
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "charter_regles", joinColumns = @JoinColumn(name = "charter_id"))
    @OrderColumn(name = "position")
    @Column(name = "regle")
    private List<String> regles = new ArrayList<>();

    private LocalDate dateEffet;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "charter_acceptances", joinColumns = @JoinColumn(name = "charter_id"))
    @OrderColumn(name = "position")
    private List<CharterAcceptance> acceptations = new ArrayList<>();
}
