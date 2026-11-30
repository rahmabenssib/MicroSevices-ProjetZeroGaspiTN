package com.awd.trustservice.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import com.awd.trustservice.model.enums.Decision;
import com.awd.trustservice.model.enums.Priorite;
import com.awd.trustservice.model.enums.StatutCase;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "moderation_cases")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ModerationCase {

    @Id
    private String id;

    private List<String> reportIds = new ArrayList<>();

    @NotBlank
    private String sellerId;

    private Priorite priorite;

    private StatutCase statut;

    private Decision decision;

    private String adminId;

    private String commentaireAdmin;

    private Instant closedAt;
}
