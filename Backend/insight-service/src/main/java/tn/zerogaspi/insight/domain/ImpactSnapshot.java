package tn.zerogaspi.insight.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "impact_snapshot")
@IdClass(ImpactSnapshot.Key.class)
public class ImpactSnapshot {

    public record Key(UUID sellerId, String period) implements Serializable {
    }

    @Id
    private UUID sellerId;
    /** Mois au format AAAA-MM. */
    @Id
    private String period;
    private int basketsSold;
    private double kgSaved;
    @Column(precision = 14, scale = 3)
    private BigDecimal dinarsRecovered;

    protected ImpactSnapshot() {
    }

    public ImpactSnapshot(UUID sellerId, String period, int basketsSold, double kgSaved, BigDecimal dinarsRecovered) {
        this.sellerId = sellerId;
        this.period = period;
        this.basketsSold = basketsSold;
        this.kgSaved = kgSaved;
        this.dinarsRecovered = dinarsRecovered;
    }

    public UUID getSellerId() { return sellerId; }
    public String getPeriod() { return period; }
    public int getBasketsSold() { return basketsSold; }
    public double getKgSaved() { return kgSaved; }
    public BigDecimal getDinarsRecovered() { return dinarsRecovered; }
}
