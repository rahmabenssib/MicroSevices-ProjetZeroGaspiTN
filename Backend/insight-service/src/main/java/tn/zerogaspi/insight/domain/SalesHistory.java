package tn.zerogaspi.insight.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

/** Hypertable TimescaleDB : une ligne par evenement de vente recu. */
@Entity
@Table(name = "sales_history")
public class SalesHistory {

    @Id
    private UUID id;
    @Column(name = "time", nullable = false)
    private Instant time;
    private UUID sellerId;
    private String offerId;
    private String category;
    @Enumerated(EnumType.STRING)
    private SalesEventType eventType;
    private int quantity;
    private BigDecimal amount;
    private double weightKg;

    protected SalesHistory() {
    }

    public SalesHistory(Instant time, UUID sellerId, String offerId, String category,
                        SalesEventType eventType, int quantity, BigDecimal amount, double weightKg) {
        this(UUID.randomUUID(), time, sellerId, offerId, category, eventType, quantity, amount, weightKg);
    }

    public SalesHistory(UUID id, Instant time, UUID sellerId, String offerId, String category,
                        SalesEventType eventType, int quantity, BigDecimal amount, double weightKg) {
        this.id = id;
        this.time = time;
        this.sellerId = sellerId;
        this.offerId = offerId;
        this.category = category;
        this.eventType = eventType;
        this.quantity = quantity;
        this.amount = amount;
        this.weightKg = weightKg;
    }

    public UUID getId() { return id; }
    public Instant getTime() { return time; }
    public UUID getSellerId() { return sellerId; }
    public String getOfferId() { return offerId; }
    public String getCategory() { return category; }
    public SalesEventType getEventType() { return eventType; }
    public int getQuantity() { return quantity; }
    public BigDecimal getAmount() { return amount; }
    public double getWeightKg() { return weightKg; }
}
