package tn.esprit.reservationservice.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.Instant;
import java.util.UUID;
@Entity
public class WaitingList {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    // Identifiant de l'offre concernée
    private String offerId;

    // Identifiant du vendeur
    private UUID sellerId;

    // Nombre de clients inscrits
    private int totalEntries;

    // Date de création de la liste
    private Instant createdAt;

    // Indique si la liste est active
    private boolean active;

    // Constructeur vide
    public WaitingList() {
    }

    public WaitingList(String offerId, UUID sellerId, int totalEntries, Instant createdAt, boolean active) {
        this.offerId = offerId;
        this.sellerId = sellerId;
        this.totalEntries = totalEntries;
        this.createdAt = createdAt;
        this.active = active;
    }

    public String getOfferId() {
        return offerId;
    }

    public void setOfferId(String offerId) {
        this.offerId = offerId;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public void setSellerId(UUID sellerId) {
        this.sellerId = sellerId;
    }

    public int getTotalEntries() {
        return totalEntries;
    }

    public void setTotalEntries(int totalEntries) {
        this.totalEntries = totalEntries;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
