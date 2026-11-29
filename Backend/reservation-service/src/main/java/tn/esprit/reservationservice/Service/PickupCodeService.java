
package tn.esprit.reservationservice.Service;

import tn.esprit.reservationservice.Entity.PickupCode;
import tn.esprit.reservationservice.Repository.PickupCodeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PickupCodeService {

    private final PickupCodeRepository pickupCodeRepository;

    // Injection du Repository
    public PickupCodeService(PickupCodeRepository pickupCodeRepository) {
        this.pickupCodeRepository = pickupCodeRepository;
    }

    // CREATE : Ajouter un code QR
    public PickupCode createPickupCode(PickupCode pickupCode) {
        return pickupCodeRepository.save(pickupCode);
    }

    // READ : Récupérer tous les codes QR
    public List<PickupCode> getAllPickupCodes() {
        return pickupCodeRepository.findAll();
    }

    // READ : Rechercher un code QR par ID
    public Optional<PickupCode> getPickupCodeById(UUID id) {
        return pickupCodeRepository.findById(id);
    }

    // UPDATE : Modifier un code QR
    public PickupCode updatePickupCode(PickupCode pickupCode) {
        return pickupCodeRepository.save(pickupCode);
    }

    // DELETE : Supprimer un code QR
    public void deletePickupCode(UUID id) {
        pickupCodeRepository.deleteById(id);
    }

    // Vérifier si le code QR est valide à une date donnée
    public boolean isPickupCodeValid(UUID id) {
        Optional<PickupCode> pickupCode = pickupCodeRepository.findById(id);

        return pickupCode.isPresent()
                && pickupCode.get().isValidAt(java.time.Instant.now());
    }
}
