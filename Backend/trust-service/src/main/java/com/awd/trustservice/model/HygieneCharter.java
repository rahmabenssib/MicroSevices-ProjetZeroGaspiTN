package com.awd.trustservice.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "hygiene_charters")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HygieneCharter {

    @Id
    private String id;

    @NotBlank
    @Indexed(unique = true)
    private String version;

    @NotEmpty
    private List<String> regles = new ArrayList<>();

    private LocalDate dateEffet;

    // Sous-document embarque (pas de collection separee en MongoDB)
    private List<CharterAcceptance> acceptations = new ArrayList<>();
}
