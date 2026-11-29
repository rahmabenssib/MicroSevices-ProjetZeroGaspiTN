package tn.zerogaspi.insight.service;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import tn.zerogaspi.insight.config.InsightProperties;
import tn.zerogaspi.insight.domain.Forecast;
import tn.zerogaspi.insight.domain.ReminderSetting;
import tn.zerogaspi.insight.event.PublishReminderDue;
import tn.zerogaspi.insight.event.ReminderPublisher;
import tn.zerogaspi.insight.repository.ReminderSettingRepository;

@Service
public class ReminderService {

    private static final Logger log = LoggerFactory.getLogger(ReminderService.class);

    private final ReminderSettingRepository settings;
    private final ForecastEngine engine;
    private final ReminderPublisher publisher;
    private final InsightProperties properties;
    private final Clock clock;

    public ReminderService(ReminderSettingRepository settings, ForecastEngine engine,
                           ReminderPublisher publisher, InsightProperties properties, Clock clock) {
        this.settings = settings;
        this.engine = engine;
        this.publisher = publisher;
        this.properties = properties;
        this.clock = clock;
    }

    /** Reglage du vendeur, ou valeur par defaut (desactive) s'il n'a rien configure. */
    public ReminderSetting get(UUID sellerId) {
        return settings.findById(sellerId)
                .orElseGet(() -> new ReminderSetting(sellerId, properties.reminder().defaultTime(), false));
    }

    public ReminderSetting configure(UUID sellerId, LocalTime time, boolean enabled) {
        ReminderSetting setting = get(sellerId);
        setting.configure(time, enabled);
        return settings.save(setting);
    }

    /** Emet PublishReminderDue pour chaque rappel actif arrive a echeance et pas encore envoye aujourd'hui. */
    public void sendDueReminders() {
        for (ReminderSetting setting : settings.findByEnabledTrue()) {
            try {
                sendIfDue(setting);
            } catch (RuntimeException e) {
                // Un vendeur en echec ne doit pas bloquer les autres.
                log.error("Rappel impossible pour le vendeur {}", setting.getSellerId(), e);
            }
        }
    }

    private void sendIfDue(ReminderSetting setting) {
        LocalDateTime now = LocalDateTime.now(clock);
        LocalDate today = now.toLocalDate();
        Duration late = Duration.between(today.atTime(setting.getTime()), now);
        if (late.isNegative() || late.toMinutes() >= properties.reminder().windowMinutes()) {
            return;
        }
        if (setting.getLastSentAt() != null
                && setting.getLastSentAt().atZone(clock.getZone()).toLocalDate().equals(today)) {
            return;
        }
        Forecast forecast = engine.forecast(setting.getSellerId(), today);
        if (forecast.getExpectedUnsold() <= 0) {
            return;
        }
        publisher.publish(new PublishReminderDue(setting.getSellerId(), forecast.getExpectedUnsold(), clock.instant()));
        setting.markSent(clock.instant());
        settings.save(setting);
    }
}
