package tn.esprit.identityservice.Models;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String email;
    private String phone;
    @Column(nullable = false)
    private String passwordHash;
    private String language;
    @Enumerated(EnumType.STRING)
    private AccountStatus status;
    private Double trustScore;
    private Instant createdAt;
    // Roles : CONSUMER, MERCHANT, COOK, ADMIN
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    // Profil commerçant (optionnel)
    @OneToOne(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private MerchantProfile merchantProfile;

    // Profil cuisinier (optionnel)
    @OneToOne(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private CookProfile cookProfile;

    // Demandes de vérification
    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private Set<VerificationRequest> verificationRequests =
            new HashSet<>();

    // Initialisation automatique
    @PrePersist
    public void prePersist() {
        createdAt = Instant.now();

        if (status == null) {
            status = AccountStatus.ACTIVE;
        }
    }

    // Ajouter un rôle
    public void addRole(Role role) {
        this.roles.add(role);
    }

    // Associer un profil commerçant
    public void setMerchantProfile(MerchantProfile profile) {
        this.merchantProfile = profile;

        if (profile != null) {
            profile.setUser(this);
        }
    }

    // Associer un profil cuisinier
    public void setCookProfile(CookProfile profile) {
        this.cookProfile = profile;

        if (profile != null) {
            profile.setUser(this);
        }
    }
}