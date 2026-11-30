package com.awd.trustservice.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import com.awd.trustservice.model.enums.Motif;
import com.awd.trustservice.model.enums.StatutReport;

import java.time.Instant;

@Document(collection = "reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Report {

    @Id
    private String id;

    @NotBlank
    private String reservationId;

    @NotBlank
    private String authorId;

    @NotBlank
    private String sellerId;

    @NotNull
    private Motif motif;

    private String description;

    private StatutReport statut;

    private Instant createdAt;
}
