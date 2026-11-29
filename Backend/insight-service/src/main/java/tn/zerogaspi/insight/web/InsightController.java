package tn.zerogaspi.insight.web;

import static tn.zerogaspi.insight.web.Caller.MERCHANT;
import static tn.zerogaspi.insight.web.Caller.SELLERS;
import static tn.zerogaspi.insight.web.Caller.USER_ID;
import static tn.zerogaspi.insight.web.Caller.USER_ROLE;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.YearMonth;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.zerogaspi.insight.domain.Forecast;
import tn.zerogaspi.insight.domain.ImpactSnapshot;
import tn.zerogaspi.insight.domain.PriceSuggestion;
import tn.zerogaspi.insight.domain.ReminderSetting;
import tn.zerogaspi.insight.service.ForecastEngine;
import tn.zerogaspi.insight.service.ReminderService;

@RestController
@RequestMapping("/api/v1/insights")
public class InsightController {

    public record ReminderRequest(@NotNull LocalTime time, @NotNull Boolean enabled) {
    }

    private final ForecastEngine engine;
    private final ReminderService reminders;
    private final Clock clock;

    public InsightController(ForecastEngine engine, ReminderService reminders, Clock clock) {
        this.engine = engine;
        this.reminders = reminders;
        this.clock = clock;
    }

    @GetMapping("/forecast")
    Forecast forecast(@RequestHeader(value = USER_ID, required = false) String userId,
                      @RequestHeader(value = USER_ROLE, required = false) String role,
                      @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        var sellerId = Caller.require(userId, role, MERCHANT);
        return engine.forecast(sellerId, date != null ? date : LocalDate.now(clock));
    }

    @GetMapping("/price-suggestion")
    PriceSuggestion priceSuggestion(
            @RequestHeader(value = USER_ID, required = false) String userId,
            @RequestHeader(value = USER_ROLE, required = false) String role,
            @RequestParam @DecimalMin("0.100") @Digits(integer = 6, fraction = 3) BigDecimal basePrice,
            @RequestParam @Min(1) @Max(10000) int stock,
            @RequestParam(required = false) @Min(0) @Max(23) Integer hour) {
        var sellerId = Caller.require(userId, role, SELLERS);
        int at = hour != null ? hour : LocalDateTime.now(clock).getHour();
        return engine.suggestPrice(sellerId, basePrice, at, stock);
    }

    @GetMapping("/impact")
    ImpactSnapshot impact(@RequestHeader(value = USER_ID, required = false) String userId,
                          @RequestHeader(value = USER_ROLE, required = false) String role,
                          @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") YearMonth period) {
        var sellerId = Caller.require(userId, role, SELLERS);
        return engine.buildImpact(sellerId, period != null ? period : YearMonth.now(clock));
    }

    @GetMapping("/reminder-settings")
    ReminderSetting reminderSetting(@RequestHeader(value = USER_ID, required = false) String userId,
                                    @RequestHeader(value = USER_ROLE, required = false) String role) {
        return reminders.get(Caller.require(userId, role, MERCHANT));
    }

    @PutMapping("/reminder-settings")
    ReminderSetting configureReminder(@RequestHeader(value = USER_ID, required = false) String userId,
                                      @RequestHeader(value = USER_ROLE, required = false) String role,
                                      @Valid @RequestBody ReminderRequest request) {
        var sellerId = Caller.require(userId, role, MERCHANT);
        return reminders.configure(sellerId, request.time(), request.enabled());
    }
}
