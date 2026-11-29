package tn.zerogaspi.insight.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Clock;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.zerogaspi.insight.config.InsightProperties;
import tn.zerogaspi.insight.domain.Forecast;
import tn.zerogaspi.insight.domain.ImpactSnapshot;
import tn.zerogaspi.insight.domain.PriceSuggestion;
import tn.zerogaspi.insight.domain.SalesEventType;
import tn.zerogaspi.insight.domain.SalesHistory;
import tn.zerogaspi.insight.repository.ForecastRepository;
import tn.zerogaspi.insight.repository.ImpactSnapshotRepository;
import tn.zerogaspi.insight.repository.PriceSuggestionRepository;
import tn.zerogaspi.insight.repository.SalesHistoryRepository;

/** Methode statistique simple (cf. risque "insight-service trop ambitieux"). */
@Service
@Transactional
public class ForecastEngine {

    static final String METHOD_WEIGHTED = "WEIGHTED_AVERAGE_SAME_WEEKDAY";
    static final String METHOD_NO_DATA = "NO_DATA";

    private static final BigDecimal PRICE_STEP = new BigDecimal("0.500");

    private final SalesHistoryRepository history;
    private final ForecastRepository forecasts;
    private final PriceSuggestionRepository suggestions;
    private final ImpactSnapshotRepository impacts;
    private final InsightProperties properties;
    private final Clock clock;

    public ForecastEngine(SalesHistoryRepository history, ForecastRepository forecasts,
                          PriceSuggestionRepository suggestions, ImpactSnapshotRepository impacts,
                          InsightProperties properties, Clock clock) {
        this.history = history;
        this.forecasts = forecasts;
        this.suggestions = suggestions;
        this.impacts = impacts;
        this.properties = properties;
        this.clock = clock;
    }

    /**
     * Invendus attendus = moyenne ponderee des invendus des memes jours de semaine precedents
     * (la semaine la plus recente pese le plus). Les semaines sans publication sont ignorees.
     */
    public Forecast forecast(UUID sellerId, LocalDate date) {
        int weeks = properties.forecast().weeks();
        double weightedSum = 0;
        double totalWeight = 0;
        int weeksWithData = 0;

        for (int w = 1; w <= weeks; w++) {
            LocalDate day = date.minusWeeks(w);
            List<SalesHistory> events = eventsBetween(sellerId, day, day.plusDays(1));
            int published = quantityOf(events, SalesEventType.PUBLISHED);
            if (published == 0) {
                continue;
            }
            int unsold = Math.max(0, published - quantityOf(events, SalesEventType.SOLD));
            int weight = weeks - w + 1;
            weightedSum += (double) unsold * weight;
            totalWeight += weight;
            weeksWithData++;
        }

        Forecast forecast = forecasts.findBySellerIdAndDate(sellerId, date)
                .orElseGet(() -> new Forecast(sellerId, date));
        if (weeksWithData == 0) {
            forecast.update(0, 0, METHOD_NO_DATA);
        } else {
            forecast.update((int) Math.round(weightedSum / totalWeight),
                    (double) weeksWithData / weeks, METHOD_WEIGHTED);
        }
        return forecasts.save(forecast);
    }

    /**
     * Regle proposee : remise de 50 %, augmentee le soir, quand le stock est grand et quand
     * il reste habituellement peu de ventes a cette heure. Prix arrondi a 0,500 DT.
     */
    public PriceSuggestion suggestPrice(UUID sellerId, BigDecimal basePrice, int hour, int stock) {
        double discount = 0.50;
        if (hour >= 20) {
            discount += 0.20;
        } else if (hour >= 18) {
            discount += 0.10;
        }
        if (stock >= 10) {
            discount += 0.10;
        } else if (stock >= 5) {
            discount += 0.05;
        }
        if (fewSalesLeft(sellerId, hour)) {
            discount += 0.05;
        }
        discount = Math.clamp(discount,
                properties.pricing().minDiscount().doubleValue(),
                properties.pricing().maxDiscount().doubleValue());

        BigDecimal exact = basePrice.multiply(BigDecimal.ONE.subtract(
                BigDecimal.valueOf(discount).setScale(2, RoundingMode.HALF_UP)));
        BigDecimal rounded = exact.divide(PRICE_STEP, 0, RoundingMode.HALF_UP).multiply(PRICE_STEP);
        // L'arrondi ne doit jamais faire sortir la remise des bornes configurees.
        BigDecimal lowest = basePrice.multiply(BigDecimal.ONE.subtract(properties.pricing().maxDiscount()));
        BigDecimal highest = basePrice.multiply(BigDecimal.ONE.subtract(properties.pricing().minDiscount()));
        BigDecimal price = rounded.compareTo(lowest) >= 0 && rounded.compareTo(highest) <= 0 ? rounded : exact;
        price = price.setScale(3, RoundingMode.HALF_UP);

        double effectiveDiscount = BigDecimal.ONE
                .subtract(price.divide(basePrice, 4, RoundingMode.HALF_UP))
                .doubleValue();

        return suggestions.save(new PriceSuggestion(sellerId, basePrice, price, effectiveDiscount,
                hour, stock, clock.instant()));
    }

    /** Bilan du mois : paniers vendus, kilos sauves, dinars recuperes. */
    public ImpactSnapshot buildImpact(UUID sellerId, YearMonth period) {
        List<SalesHistory> sold = eventsBetween(sellerId, period.atDay(1), period.plusMonths(1).atDay(1))
                .stream()
                .filter(e -> e.getEventType() == SalesEventType.SOLD)
                .toList();

        int baskets = sold.stream().mapToInt(SalesHistory::getQuantity).sum();
        double kg = sold.stream().mapToDouble(SalesHistory::getWeightKg).sum();
        BigDecimal dinars = sold.stream().map(SalesHistory::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return impacts.save(new ImpactSnapshot(sellerId, period.toString(), baskets, kg, dinars));
    }

    /** Vrai si moins de 25 % des ventes des 28 derniers jours ont lieu a partir de cette heure. */
    private boolean fewSalesLeft(UUID sellerId, int hour) {
        ZoneId zone = properties.zone();
        LocalDate today = LocalDate.now(clock);
        List<SalesHistory> sold = eventsBetween(sellerId, today.minusDays(28), today.plusDays(1))
                .stream()
                .filter(e -> e.getEventType() == SalesEventType.SOLD)
                .toList();
        int total = sold.stream().mapToInt(SalesHistory::getQuantity).sum();
        if (total < 5) {
            return false; // pas assez de donnees pour conclure
        }
        int later = sold.stream()
                .filter(e -> e.getTime().atZone(zone).getHour() >= hour)
                .mapToInt(SalesHistory::getQuantity)
                .sum();
        return (double) later / total < 0.25;
    }

    private List<SalesHistory> eventsBetween(UUID sellerId, LocalDate from, LocalDate to) {
        ZoneId zone = properties.zone();
        return history.findBySellerIdAndTimeGreaterThanEqualAndTimeLessThan(sellerId,
                from.atStartOfDay(zone).toInstant(), to.atStartOfDay(zone).toInstant());
    }

    private static int quantityOf(List<SalesHistory> events, SalesEventType type) {
        return events.stream()
                .filter(e -> e.getEventType() == type)
                .mapToInt(SalesHistory::getQuantity)
                .sum();
    }
}
