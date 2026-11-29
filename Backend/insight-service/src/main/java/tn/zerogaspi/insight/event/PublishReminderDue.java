package tn.zerogaspi.insight.event;

import java.time.Instant;
import java.util.UUID;

/** Evenement emis par insight-service, a destination de notification-service. */
public record PublishReminderDue(UUID sellerId, int expectedUnsold, Instant dueAt) {
}
