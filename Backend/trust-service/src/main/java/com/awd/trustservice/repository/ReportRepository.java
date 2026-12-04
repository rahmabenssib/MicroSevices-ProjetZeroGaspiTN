package com.awd.trustservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.awd.trustservice.model.Report;
import com.awd.trustservice.model.enums.StatutReport;

import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {

    List<Report> findBySellerId(String sellerId);

    List<Report> findByStatut(StatutReport statut);
}
