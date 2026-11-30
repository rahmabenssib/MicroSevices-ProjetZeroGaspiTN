package com.awd.trustservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.awd.trustservice.model.Report;
import com.awd.trustservice.model.enums.StatutReport;
import com.awd.trustservice.service.ReportService;

import java.util.List;

@RestController
@RequestMapping("/api/trust/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    // GET /api/trust/reports            -> tous
    // GET /api/trust/reports?statut=EN_ATTENTE
    @GetMapping
    public List<Report> getAll(@RequestParam(required = false) StatutReport statut) {
        return reportService.findAll(statut);
    }

    @GetMapping("/{id}")
    public Report getById(@PathVariable String id) {
        return reportService.findById(id);
    }

    @GetMapping("/seller/{sellerId}")
    public List<Report> getBySeller(@PathVariable String sellerId) {
        return reportService.findBySeller(sellerId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Report create(@Valid @RequestBody Report report) {
        return reportService.create(report);
    }

    @PutMapping("/{id}")
    public Report update(@PathVariable String id, @Valid @RequestBody Report report) {
        return reportService.update(id, report);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        reportService.delete(id);
    }
}
