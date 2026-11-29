package tn.zerogaspi.insight.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.zerogaspi.insight.config.InsightProperties;
import tn.zerogaspi.insight.domain.SalesEventType;
import tn.zerogaspi.insight.domain.SalesHistory;
import tn.zerogaspi.insight.repository.ForecastRepository;
import tn.zerogaspi.insight.repository.ImpactSnapshotRepository;
import tn.zerogaspi.insight.repository.PriceSuggestionRepository;
import tn.zerogaspi.insight.repository.SalesHistoryRepository;

class ForecastEngineTest {

    private static final ZoneId TUNIS = ZoneId.of("Africa/Tunis");
    private static final LocalDate TODAY = LocalDate.of(2026, 11, 29);

    private final UUID seller = UUID.randomUUID();
    private final List<SalesHistory> events = new ArrayList<>();
    private ForecastEngine engine;

    @BeforeEach
    void setUp() {
        SalesHistoryRepository history = mock(SalesHistoryRepository.class);
        when(history.findBySellerIdAndTimeGreaterThanEqualAndTimeLessThan(eq(seller), any(), any()))
                .thenAnswer(call -> {
                    Instant from = call.getArgument(1);
                    Instant to = call.getArgument(2);
                    return events.stream()
                            .filter(e -> !e.getTime().isBefore(from) && e.getTime().isBefore(to))
                            .toList();
                });
        ForecastRepository forecasts = mock(ForecastRepository.class);
        when(forecasts.findBySellerIdAndDate(any(), any())).thenReturn(Optional.empty());
        when(forecasts.save(any())).thenAnswer(call -> call.getArgument(0));
        PriceSuggestionRepository suggestions = mock(PriceSuggestionRepository.class);
        when(suggestions.save(any())).thenAnswer(call -> call.getArgument(0));
        ImpactSnapshotRepository impacts = mock(ImpactSnapshotRepository.class);
        when(impacts.save(any())).thenAnswer(call -> call.getArgument(0));

        InsightProperties properties = new InsightProperties(TUNIS,
                new InsightProperties.Forecast(4),
                new InsightProperties.Pricing(new BigDecimal("0.30"), new BigDecimal("0.70")),
                new InsightProperties.Impact(1.0),
                new InsightProperties.Reminder(LocalTime.of(18, 0), 15));
        Clock clock = Clock.fixed(TODAY.atTime(18, 0).atZone(TUNIS).toInstant(), TUNIS);
        engine = new ForecastEngine(history, forecasts, suggestions, impacts, properties, clock);
    }

    private void add(LocalDate day, SalesEventType type, int quantity, String amount) {
        events.add(new SalesHistory(day.atTime(12, 0).atZone(TUNIS).toInstant(), seller, "offer",
                "bakery", type, quantity, new BigDecimal(amount), quantity * 1.5));
    }

    @Test
    void forecastWeighsRecentWeeksMore() {
        // semaine -1 : 10 publies, 4 vendus (6 invendus, poids 4)
        add(TODAY.minusWeeks(1), SalesEventType.PUBLISHED, 10, "0");
        add(TODAY.minusWeeks(1), SalesEventType.SOLD, 4, "16");
        // semaine -2 : 10 publies, 9 vendus (1 invendu, poids 3)
        add(TODAY.minusWeeks(2), SalesEventType.PUBLISHED, 10, "0");
        add(TODAY.minusWeeks(2), SalesEventType.SOLD, 9, "36");

        var forecast = engine.forecast(seller, TODAY);

        assertThat(forecast.getExpectedUnsold()).isEqualTo(4); // (6*4 + 1*3) / 7 = 3,86
        assertThat(forecast.getConfidence()).isEqualTo(0.5);
    }

    @Test
    void forecastWithoutHistoryIsZero() {
        var forecast = engine.forecast(seller, TODAY);

        assertThat(forecast.getExpectedUnsold()).isZero();
        assertThat(forecast.getMethod()).isEqualTo(ForecastEngine.METHOD_NO_DATA);
    }

    @Test
    void priceMatchesTheSequenceDiagramExample() {
        var suggestion = engine.suggestPrice(seller, new BigDecimal("12"), 18, 5);

        assertThat(suggestion.getSuggestedPrice()).isEqualByComparingTo("4.000");
        assertThat(suggestion.getDiscountRate()).isBetween(0.66, 0.67);
    }

    @Test
    void roundingNeverExceedsMaximumDiscount() {
        // 20 h et stock >= 10 : remise plafonnee a 70 %, soit 3,600 DT (et non 3,500)
        var suggestion = engine.suggestPrice(seller, new BigDecimal("12"), 20, 10);

        assertThat(suggestion.getSuggestedPrice()).isEqualByComparingTo("3.600");
        assertThat(suggestion.getDiscountRate()).isEqualTo(0.70);
    }

    @Test
    void tinyPriceStaysBelowBaseAndPositive() {
        var suggestion = engine.suggestPrice(seller, new BigDecimal("0.500"), 10, 1);

        assertThat(suggestion.getSuggestedPrice()).isPositive().isLessThan(new BigDecimal("0.500"));
    }

    @Test
    void impactCountsOnlySalesOfTheMonth() {
        add(LocalDate.of(2026, 11, 1), SalesEventType.SOLD, 2, "8.000");
        add(LocalDate.of(2026, 11, 20), SalesEventType.SOLD, 1, "4.500");
        add(LocalDate.of(2026, 11, 20), SalesEventType.PUBLISHED, 9, "0");
        add(LocalDate.of(2026, 10, 31), SalesEventType.SOLD, 7, "28.000");

        var impact = engine.buildImpact(seller, YearMonth.of(2026, 11));

        assertThat(impact.getBasketsSold()).isEqualTo(3);
        assertThat(impact.getKgSaved()).isEqualTo(4.5);
        assertThat(impact.getDinarsRecovered()).isEqualByComparingTo("12.500");
    }
}
