
package tn.esprit.reservationservice.Controller;

import tn.esprit.reservationservice.Entity.PickupCode;
import tn.esprit.reservationservice.Service.PickupCodeService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/pickup-codes")
public class PickupCodeController {

    private final PickupCodeService pickupCodeService;

    public PickupCodeController(PickupCodeService pickupCodeService) {
        this.pickupCodeService = pickupCodeService;
    }

    // CREATE
    @PostMapping
    public PickupCode createPickupCode(@RequestBody PickupCode pickupCode) {
        return pickupCodeService.createPickupCode(pickupCode);
    }

    // READ : Tous les codes
    @GetMapping
    public List<PickupCode> getAllPickupCodes() {
        return pickupCodeService.getAllPickupCodes();
    }

    // READ : Code par ID
    @GetMapping("/{id}")
    public Optional<PickupCode> getPickupCodeById(@PathVariable UUID id) {
        return pickupCodeService.getPickupCodeById(id);
    }

    // UPDATE
    @PutMapping
    public PickupCode updatePickupCode(@RequestBody PickupCode pickupCode) {
        return pickupCodeService.updatePickupCode(pickupCode);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deletePickupCode(@PathVariable UUID id) {
        pickupCodeService.deletePickupCode(id);
    }

    // Vérifier la validité du code
    @GetMapping("/{id}/validate")
    public boolean validatePickupCode(@PathVariable UUID id) {
        return pickupCodeService.isPickupCodeValid(id);
    }
}
