package tn.zerogaspi.insight.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** Implementation provisoire : aucun broker configure, l'evenement est seulement journalise. */
@Component
public class LoggingReminderPublisher implements ReminderPublisher {

    private static final Logger log = LoggerFactory.getLogger(LoggingReminderPublisher.class);

    @Override
    public void publish(PublishReminderDue event) {
        log.info("PublishReminderDue sellerId={} expectedUnsold={} dueAt={}",
                event.sellerId(), event.expectedUnsold(), event.dueAt());
    }
}
