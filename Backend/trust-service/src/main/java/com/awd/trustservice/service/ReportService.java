package com.awd.trustservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.awd.trustservice.exception.ResourceNotFoundException;
import com.awd.trustservice.model.Report;
import com.awd.trustservice.model.enums.StatutReport;
import com.awd.trustservice.repository.ReportRepository;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ReportRepository reportRepository;

    public List<Report> findAll(StatutReport statut) {
        return statut == null ? reportRepository.findAll() : reportRepository.findByStatut(statut);
    }

    public Report findById(Long id) {
        return reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report", String.valueOf(id)));
    }

    public List<Report> findBySeller(String sellerId) {
        return reportRepository.findBySellerId(sellerId);
    }

    public Report create(Report report) {
        report.setId(null);
        report.setStatut(StatutReport.EN_ATTENTE);   // tout signalement commence en attente
        report.setCreatedAt(Instant.now());
        return reportRepository.save(report);
    }

    public Report update(Long id, Report data) {
        Report existing = findById(id);
        existing.setMotif(data.getMotif());
        existing.setDescription(data.getDescription());
        if (data.getStatut() != null) {
            existing.setStatut(data.getStatut());
        }
        return reportRepository.save(existing);
    }

    public void delete(Long id) {
        reportRepository.delete(findById(id));
    }
}
