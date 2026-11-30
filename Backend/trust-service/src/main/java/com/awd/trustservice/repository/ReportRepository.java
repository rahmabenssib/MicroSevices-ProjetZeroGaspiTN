package com.awd.trustservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.awd.trustservice.model.Report;
import com.awd.trustservice.model.enums.StatutReport;

import java.util.List;

@Repository
public interface ReportRepository extends MongoRepository<Report, String> {

    List<Report> findBySellerId(String sellerId);

    List<Report> findByStatut(StatutReport statut);
}
