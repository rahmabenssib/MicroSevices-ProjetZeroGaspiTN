package tn.zerogaspi.insight.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "reminder_setting")
public class ReminderSetting {

    @Id
    private UUID sellerId;
    @Column(name = "reminder_time")
    private LocalTime time;
    private boolean enabled;
    private Instant lastSentAt;

    protected ReminderSetting() {
    }

    public ReminderSetting(UUID sellerId, LocalTime time, boolean enabled) {
        this.sellerId = sellerId;
        this.time = time;
        this.enabled = enabled;
    }

    public void configure(LocalTime time, boolean enabled) {
        this.time = time;
        this.enabled = enabled;
    }

    public void markSent(Instant at) {
        this.lastSentAt = at;
    }

    public UUID getSellerId() { return sellerId; }
    public LocalTime getTime() { return time; }
    public boolean isEnabled() { return enabled; }
    public Instant getLastSentAt() { return lastSentAt; }
}
