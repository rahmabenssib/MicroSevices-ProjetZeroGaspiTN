package com.awd.trustservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.awd.trustservice.model.HygieneCharter;
import com.awd.trustservice.service.HygieneCharterService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/trust/charter")
@RequiredArgsConstructor
public class HygieneCharterController {

    private final HygieneCharterService charterService;

    // ---------- CRUD (administrateur) ----------

    @GetMapping
    public List<HygieneCharter> getAll() {
        return charterService.findAll();
    }

    @GetMapping("/{id}")
    public HygieneCharter getById(@PathVariable String id) {
        return charterService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HygieneCharter create(@Valid @RequestBody HygieneCharter charter) {
        return charterService.create(charter);
    }

    @PutMapping("/{id}")
    public HygieneCharter update(@PathVariable String id, @Valid @RequestBody HygieneCharter charter) {
        return charterService.update(id, charter);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        charterService.delete(id);
    }

    // ---------- Cuisinier / catalog-service ----------

    @GetMapping("/current")
    public HygieneCharter current() {
        return charterService.current();
    }

    // Body : { "cookId": "..." }
    @PostMapping("/accept")
    public HygieneCharter accept(@RequestBody Map<String, String> body) {
        return charterService.accept(body.get("cookId"));
    }

    @GetMapping("/status/{cookId}")
    public Map<String, Object> status(@PathVariable String cookId) {
        return Map.of("cookId", cookId, "accepted", charterService.hasAcceptedCurrent(cookId));
    }
}
