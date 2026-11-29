
package tn.esprit.reservationservice.Controller;

import tn.esprit.reservationservice.Entity.CommissionLedger;
import tn.esprit.reservationservice.Service.CommissionLedgerService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/commissions")
public class CommissionLedgerController {

    private final CommissionLedgerService commissionService;

    public CommissionLedgerController(CommissionLedgerService commissionService) {
        this.commissionService = commissionService;
    }

    // Calculer et enregistrer une commission
    @PostMapping("/calculate")
    public CommissionLedger calculateCommission(
            @RequestBody CommissionLedger ledger) {
        return commissionService.calculateCommission(ledger);
    }

    // Afficher toutes les commissions
    @GetMapping
    public List<CommissionLedger> getAllCommissions() {
        return commissionService.getAllCommissions();
    }

    // Afficher une commission par ID
    @GetMapping("/{id}")
    public Optional<CommissionLedger> getCommissionById(@PathVariable UUID id) {
        return commissionService.getCommissionById(id);
    }

    // Modifier une commission
    @PutMapping
    public CommissionLedger updateCommission(
            @RequestBody CommissionLedger ledger) {
        return commissionService.updateCommission(ledger);
    }

    // Supprimer une commission
    @DeleteMapping("/{id}")
    public void deleteCommission(@PathVariable UUID id) {
        commissionService.deleteCommission(id);
    }
}
