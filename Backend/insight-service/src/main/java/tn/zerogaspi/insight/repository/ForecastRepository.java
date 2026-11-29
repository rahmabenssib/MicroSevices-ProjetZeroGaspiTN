package tn.zerogaspi.insight.repository;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.zerogaspi.insight.domain.Forecast;

public interface ForecastRepository extends JpaRepository<Forecast, UUID> {

    Optional<Forecast> findBySellerIdAndDate(UUID sellerId, LocalDate date);
}
