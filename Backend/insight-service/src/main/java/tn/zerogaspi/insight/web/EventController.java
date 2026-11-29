package tn.zerogaspi.insight.web;

import jakarta.validation.Valid;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.zerogaspi.insight.event.SalesEvent;
import tn.zerogaspi.insight.service.SalesHistoryService;

/** Remplace le broker en developpement. Sans authentification : ne jamais activer en production. */
@RestController
@RequestMapping("/api/v1/insights/events")
@ConditionalOnProperty(name = "insight.events.http-ingestion-enabled", havingValue = "true")
public class EventController {

    private final SalesHistoryService history;

    public EventController(SalesHistoryService history) {
        this.history = history;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    void receive(@Valid @RequestBody SalesEvent event) {
        history.record(event);
    }
}
