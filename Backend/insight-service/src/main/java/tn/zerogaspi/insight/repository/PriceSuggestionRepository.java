package tn.zerogaspi.insight.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.zerogaspi.insight.domain.PriceSuggestion;

public interface PriceSuggestionRepository extends JpaRepository<PriceSuggestion, UUID> {
}
