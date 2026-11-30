package tn.zerogaspi.insight.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "price_suggestion")
public class PriceSuggestion {

    @Id
    private UUID id;
    private UUID sellerId;
    @Column(precision = 12, scale = 3)
    private BigDecimal basePrice;
    @Column(precision = 12, scale = 3)
    private BigDecimal suggestedPrice;
    private double discountRate;
    @Column(name = "hour_of_day")
    private int hour;
    private int stockLevel;
    private Instant computedAt;

    protected PriceSuggestion() {
    }

    public PriceSuggestion(UUID sellerId, BigDecimal basePrice, BigDecimal suggestedPrice,
                           double discountRate, int hour, int stockLevel, Instant computedAt) {
        this.id = UUID.randomUUID();
        this.sellerId = sellerId;
        this.basePrice = basePrice;
        this.suggestedPrice = suggestedPrice;
        this.discountRate = discountRate;
        this.hour = hour;
        this.stockLevel = stockLevel;
        this.computedAt = computedAt;
    }

    public UUID getId() { return id; }
    public UUID getSellerId() { return sellerId; }
    public BigDecimal getBasePrice() { return basePrice; }
    public BigDecimal getSuggestedPrice() { return suggestedPrice; }
    public double getDiscountRate() { return discountRate; }
    public int getHour() { return hour; }
    public int getStockLevel() { return stockLevel; }
    public Instant getComputedAt() { return computedAt; }
}
