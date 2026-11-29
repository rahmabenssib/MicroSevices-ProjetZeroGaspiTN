package tn.esprit.identityservice.Services;

import org.springframework.stereotype.Service;
import tn.esprit.identityservice.Models.VerificationRequest;
import tn.esprit.identityservice.Repositories.VerificationRequestRepository;

import java.util.List;

@Service
public class VerificationRequestServiceImpl implements VerificationRequestService {

    private final VerificationRequestRepository verificationRequestRepository;

    public VerificationRequestServiceImpl(
            VerificationRequestRepository verificationRequestRepository) {
        this.verificationRequestRepository = verificationRequestRepository;
    }

    @Override
    public VerificationRequest addVerificationRequest(VerificationRequest request) {
        return verificationRequestRepository.save(request);
    }

    @Override
    public List<VerificationRequest> getAllVerificationRequests() {
        return verificationRequestRepository.findAll();
    }

    @Override
    public VerificationRequest getVerificationRequestById(Long id) {
        return verificationRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Verification request not found"));
    }

    @Override
    public VerificationRequest updateVerificationRequest(Long id, VerificationRequest request) {
        VerificationRequest existingRequest = getVerificationRequestById(id);

        existingRequest.setProfileType(request.getProfileType());
        existingRequest.setDocuments(request.getDocuments());
        existingRequest.setStatus(request.getStatus());
        existingRequest.setReviewedBy(request.getReviewedBy());
        existingRequest.setRejectionReason(request.getRejectionReason());

        return verificationRequestRepository.save(existingRequest);
    }

    @Override
    public void deleteVerificationRequest(Long id) {
        verificationRequestRepository.deleteById(id);
    }
}
