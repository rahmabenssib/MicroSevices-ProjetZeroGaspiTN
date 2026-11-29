package tn.esprit.identityservice.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "verification_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VerificationRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private ProfileType profileType;

    @ElementCollection
    @CollectionTable(
            name = "verification_documents",
            joinColumns = @JoinColumn(name = "request_id")
    )
    @Column(name = "document")
    private List<String> documents = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private VerificationStatus status =
            VerificationStatus.PENDING;

    private Instant submittedAt;

    private Long reviewedBy;

    private String rejectionReason;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;

    @PrePersist
    public void prePersist() {
        if (submittedAt == null) {
            submittedAt = Instant.now();
        }

        if (status == null) {
            status = VerificationStatus.PENDING;
        }
    }
}
