package tn.zerogaspi.insight.web;

import static tn.zerogaspi.insight.web.Caller.SELLERS;
import static tn.zerogaspi.insight.web.Caller.USER_ID;
import static tn.zerogaspi.insight.web.Caller.USER_ROLE;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.zerogaspi.insight.domain.SalesHistory;
import tn.zerogaspi.insight.service.SalesHistoryService;
import tn.zerogaspi.insight.service.SalesRecord;

/** CRUD de l'historique des ventes du vendeur connecte. */
@RestController
@RequestMapping("/api/v1/insights/sales")
public class SalesController {

    public record SalesPage(List<SalesHistory> items, int page, int size, long total) {
    }

    private final SalesHistoryService sales;

    public SalesController(SalesHistoryService sales) {
        this.sales = sales;
    }

    @GetMapping
    SalesPage list(@RequestHeader(value = USER_ID, required = false) String userId,
                   @RequestHeader(value = USER_ROLE, required = false) String role,
                   @RequestParam(defaultValue = "0") @Min(0) int page,
                   @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size) {
        var result = sales.list(Caller.require(userId, role, SELLERS), page, size);
        return new SalesPage(result.getContent(), page, size, result.getTotalElements());
    }

    @GetMapping("/{id}")
    SalesHistory get(@RequestHeader(value = USER_ID, required = false) String userId,
                     @RequestHeader(value = USER_ROLE, required = false) String role,
                     @PathVariable UUID id) {
        return sales.get(Caller.require(userId, role, SELLERS), id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    SalesHistory create(@RequestHeader(value = USER_ID, required = false) String userId,
                        @RequestHeader(value = USER_ROLE, required = false) String role,
                        @Valid @RequestBody SalesRecord record) {
        return sales.create(Caller.require(userId, role, SELLERS), record);
    }

    @PutMapping("/{id}")
    SalesHistory update(@RequestHeader(value = USER_ID, required = false) String userId,
                        @RequestHeader(value = USER_ROLE, required = false) String role,
                        @PathVariable UUID id,
                        @Valid @RequestBody SalesRecord record) {
        return sales.update(Caller.require(userId, role, SELLERS), id, record);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@RequestHeader(value = USER_ID, required = false) String userId,
                @RequestHeader(value = USER_ROLE, required = false) String role,
                @PathVariable UUID id) {
        sales.delete(Caller.require(userId, role, SELLERS), id);
    }
}
