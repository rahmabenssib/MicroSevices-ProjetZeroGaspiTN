package tn.zerogaspi.insight.service;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.zerogaspi.insight.config.InsightProperties;
import tn.zerogaspi.insight.domain.SalesEventType;
import tn.zerogaspi.insight.domain.SalesHistory;
import tn.zerogaspi.insight.event.SalesEvent;
import tn.zerogaspi.insight.repository.SalesHistoryRepository;

/** Historique des ventes : alimente par les evenements et gere (CRUD) par le vendeur. */
@Service
@Transactional
public class SalesHistoryService {

    private final SalesHistoryRepository history;
    private final InsightProperties properties;
    private final Clock clock;

    public SalesHistoryService(SalesHistoryRepository history, InsightProperties properties, Clock clock) {
        this.history = history;
        this.properties = properties;
        this.clock = clock;
    }

    /** Le futur consommateur du broker appellera cette methode. */
    public void record(SalesEvent event) {
        SalesEventType type = switch (event.eventName()) {
            case OfferPublished -> SalesEventType.PUBLISHED;
            case PickupConfirmed -> SalesEventType.SOLD;
            case ReservationExpired -> SalesEventType.EXPIRED;
        };
        Instant time = event.occurredAt() != null ? event.occurredAt() : clock.instant();
        history.save(toEntity(UUID.randomUUID(), event.sellerId(), new SalesRecord(time, type,
                event.offerId(), event.category(), event.quantity(), event.amount(), event.weightKg())));
    }

    @Transactional(readOnly = true)
    public Page<SalesHistory> list(UUID sellerId, int page, int size) {
        Sort newestFirst = Sort.by(Sort.Order.desc("time"), Sort.Order.asc("id"));
        return history.findBySellerId(sellerId, PageRequest.of(page, size, newestFirst));
    }

    @Transactional(readOnly = true)
    public SalesHistory get(UUID sellerId, UUID id) {
        return history.findByIdAndSellerId(id, sellerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vente introuvable"));
    }

    public SalesHistory create(UUID sellerId, SalesRecord record) {
        return history.save(toEntity(UUID.randomUUID(), sellerId, record));
    }

    /**
     * Supprime puis reinsere avec le meme identifiant : TimescaleDB refuse un UPDATE qui
     * deplace une ligne vers un autre chunk (changement de date).
     */
    public SalesHistory update(UUID sellerId, UUID id, SalesRecord record) {
        history.delete(get(sellerId, id));
        history.flush();
        return history.save(toEntity(id, sellerId, record));
    }

    public void delete(UUID sellerId, UUID id) {
        history.delete(get(sellerId, id));
    }

    private SalesHistory toEntity(UUID id, UUID sellerId, SalesRecord record) {
        return new SalesHistory(
                id,
                record.time(),
                sellerId,
                record.offerId(),
                record.category(),
                record.eventType(),
                record.quantity(),
                record.amount() != null ? record.amount() : BigDecimal.ZERO,
                record.weightKg() != null ? record.weightKg()
                        : record.quantity() * properties.impact().defaultWeightKg());
    }
}
