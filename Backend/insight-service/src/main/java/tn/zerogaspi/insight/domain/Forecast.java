package tn.zerogaspi.insight.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "forecast")
public class Forecast {

    @Id
    private UUID id;
    private UUID sellerId;
    @Column(name = "forecast_date")
    private LocalDate date;
    private int expectedUnsold;
    private double confidence;
    private String method;

    protected Forecast() {
    }

    public Forecast(UUID sellerId, LocalDate date) {
        this.id = UUID.randomUUID();
        this.sellerId = sellerId;
        this.date = date;
    }

    public void update(int expectedUnsold, double confidence, String method) {
        this.expectedUnsold = expectedUnsold;
        this.confidence = confidence;
        this.method = method;
    }

    public UUID getId() { return id; }
    public UUID getSellerId() { return sellerId; }
    public LocalDate getDate() { return date; }
    public int getExpectedUnsold() { return expectedUnsold; }
    public double getConfidence() { return confidence; }
    public String getMethod() { return method; }
}
