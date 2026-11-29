package tn.zerogaspi.insight.config;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.time.ZoneId;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "insight")
public record InsightProperties(ZoneId zone, Forecast forecast, Pricing pricing, Impact impact, Reminder reminder) {

    public record Forecast(int weeks) {
    }

    public record Pricing(BigDecimal minDiscount, BigDecimal maxDiscount) {
    }

    public record Impact(double defaultWeightKg) {
    }

    public record Reminder(LocalTime defaultTime, int windowMinutes) {
    }
}
