package tn.zerogaspi.insight.repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.zerogaspi.insight.domain.SalesHistory;

public interface SalesHistoryRepository extends JpaRepository<SalesHistory, UUID> {

    Page<SalesHistory> findBySellerId(UUID sellerId, Pageable pageable);

    /** Filtre aussi par vendeur : personne ne peut lire ou modifier les lignes d'un autre. */
    Optional<SalesHistory> findByIdAndSellerId(UUID id, UUID sellerId);

    /** Evenements d'un vendeur dans l'intervalle [from, to[. */
    List<SalesHistory> findBySellerIdAndTimeGreaterThanEqualAndTimeLessThan(UUID sellerId, Instant from, Instant to);
}
