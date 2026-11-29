
package tn.esprit.reservationservice.Service;

import tn.esprit.reservationservice.Entity.CommissionLedger;
import tn.esprit.reservationservice.Repository.CommissionLedgerRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CommissionLedgerService {

    private final CommissionLedgerRepository commissionRepository;

    public CommissionLedgerService(CommissionLedgerRepository commissionRepository) {
        this.commissionRepository = commissionRepository;
    }

    // Calculer et enregistrer une commission
    public CommissionLedger calculateCommission(CommissionLedger ledger) {

        BigDecimal commission = ledger.getTotalAmount()
                .multiply(ledger.getCommissionRate())
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        ledger.setCommissionAmount(commission);
        ledger.setCalculatedAt(Instant.now());

        return commissionRepository.save(ledger);
    }

    // Récupérer toutes les commissions
    public List<CommissionLedger> getAllCommissions() {
        return commissionRepository.findAll();
    }

    // Récupérer une commission par son ID
    public Optional<CommissionLedger> getCommissionById(UUID id) {
        return commissionRepository.findById(id);
    }

    // Modifier une commission
    public CommissionLedger updateCommission(CommissionLedger ledger) {

        ledger.setCommissionAmount(
                ledger.getTotalAmount()
                        .multiply(ledger.getCommissionRate())
                        .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP)
        );

        ledger.setCalculatedAt(Instant.now());

        return commissionRepository.save(ledger);
    }

    // Supprimer une commission
    public void deleteCommission(UUID id) {
        commissionRepository.deleteById(id);
    }
}
