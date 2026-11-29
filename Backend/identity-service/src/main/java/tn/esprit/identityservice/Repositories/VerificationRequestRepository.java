package tn.esprit.identityservice.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.identityservice.Models.VerificationRequest;
import tn.esprit.identityservice.Models.VerificationStatus;

import java.util.List;

public interface VerificationRequestRepository
        extends JpaRepository<VerificationRequest, Long> {

    List<VerificationRequest> findByStatus(
            VerificationStatus status
    );
}
