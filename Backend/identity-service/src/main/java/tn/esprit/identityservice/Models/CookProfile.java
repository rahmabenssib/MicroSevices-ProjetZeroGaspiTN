package tn.esprit.identityservice.Models;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "cook_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CookProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String displayName;
    private String zone;
    private boolean charterAccepted;
    private boolean verified;

    @OneToOne
    @JoinColumn(name = "user_id",
            nullable = false,
            unique = true)
    private User user;
}