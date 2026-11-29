package tn.zerogaspi.insight.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import tn.zerogaspi.insight.config.InsightProperties;
import tn.zerogaspi.insight.domain.Forecast;
import tn.zerogaspi.insight.domain.ReminderSetting;
import tn.zerogaspi.insight.event.ReminderPublisher;
import tn.zerogaspi.insight.repository.ReminderSettingRepository;

class ReminderServiceTest {

    private static final ZoneId TUNIS = ZoneId.of("Africa/Tunis");
    private static final LocalDate TODAY = LocalDate.of(2026, 11, 29);

    private final UUID seller = UUID.randomUUID();
    private final ReminderSettingRepository settings = mock(ReminderSettingRepository.class);
    private final ForecastEngine engine = mock(ForecastEngine.class);
    private final ReminderPublisher publisher = mock(ReminderPublisher.class);

    private ReminderService serviceAt(int hour, int minute, int expectedUnsold) {
        Forecast forecast = new Forecast(seller, TODAY);
        forecast.update(expectedUnsold, 1, "TEST");
        when(engine.forecast(seller, TODAY)).thenReturn(forecast);
        InsightProperties properties = new InsightProperties(TUNIS, null, null, null,
                new InsightProperties.Reminder(LocalTime.of(18, 0), 15));
        Clock clock = Clock.fixed(TODAY.atTime(hour, minute).atZone(TUNIS).toInstant(), TUNIS);
        return new ReminderService(settings, engine, publisher, properties, clock);
    }

    private void enabledAt18h() {
        when(settings.findByEnabledTrue())
                .thenReturn(List.of(new ReminderSetting(seller, LocalTime.of(18, 0), true)));
    }

    @Test
    void publishesOnlyOncePerDay() {
        enabledAt18h();
        ReminderService service = serviceAt(18, 0, 5);

        service.sendDueReminders();
        service.sendDueReminders();

        verify(publisher, times(1)).publish(any());
    }

    @Test
    void staysSilentBeforeTheTime() {
        enabledAt18h();

        serviceAt(17, 59, 5).sendDueReminders();

        verify(publisher, never()).publish(any());
    }

    @Test
    void staysSilentWhenNothingIsExpectedUnsold() {
        enabledAt18h();

        serviceAt(18, 0, 0).sendDueReminders();

        verify(publisher, never()).publish(any());
    }
}
