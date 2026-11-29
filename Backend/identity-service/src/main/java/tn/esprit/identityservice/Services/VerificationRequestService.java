package tn.esprit.identityservice.Services;

import tn.esprit.identityservice.Models.VerificationRequest;
import java.util.List;

public interface VerificationRequestService {

    VerificationRequest addVerificationRequest(VerificationRequest request);

    List<VerificationRequest> getAllVerificationRequests();

    VerificationRequest getVerificationRequestById(Long id);

    VerificationRequest updateVerificationRequest(Long id, VerificationRequest request);

    void deleteVerificationRequest(Long id);
}
