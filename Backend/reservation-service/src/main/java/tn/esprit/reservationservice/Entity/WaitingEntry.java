package tn.esprit.reservationservice.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.Instant;
import java.util.UUID;
@Entity
public class WaitingEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID waitingListId;

    private UUID consumerId;

    private int position;

    private Instant joinedAt;

    private boolean notified;

    public WaitingEntry() {
    }

    public WaitingEntry(UUID id, UUID waitingListId, UUID consumerId, int position, Instant joinedAt, boolean notified) {
        this.id = id;
        this.waitingListId = waitingListId;
        this.consumerId = consumerId;
        this.position = position;
        this.joinedAt = joinedAt;
        this.notified = notified;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getWaitingListId() {
        return waitingListId;
    }

    public void setWaitingListId(UUID waitingListId) {
        this.waitingListId = waitingListId;
    }

    public UUID getConsumerId() {
        return consumerId;
    }

    public void setConsumerId(UUID consumerId) {
        this.consumerId = consumerId;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public Instant getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(Instant joinedAt) {
        this.joinedAt = joinedAt;
    }

    public boolean isNotified() {
        return notified;
    }

    public void setNotified(boolean notified) {
        this.notified = notified;
    }
}
