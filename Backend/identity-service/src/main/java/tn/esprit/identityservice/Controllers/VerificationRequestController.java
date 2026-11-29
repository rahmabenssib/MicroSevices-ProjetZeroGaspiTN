package tn.esprit.identityservice.Controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.identityservice.Models.VerificationRequest;
import tn.esprit.identityservice.Services.VerificationRequestService;

import java.util.List;

@RestController
@RequestMapping("/verification-requests")
public class VerificationRequestController {

    private final VerificationRequestService verificationRequestService;

    public VerificationRequestController(
            VerificationRequestService verificationRequestService) {
        this.verificationRequestService = verificationRequestService;
    }

    // CREATE
    @PostMapping("/add")
    public VerificationRequest addVerificationRequest(
            @RequestBody VerificationRequest request) {
        return verificationRequestService.addVerificationRequest(request);
    }

    // READ ALL
    @GetMapping("/all")
    public List<VerificationRequest> getAllVerificationRequests() {
        return verificationRequestService.getAllVerificationRequests();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public VerificationRequest getVerificationRequestById(
            @PathVariable Long id) {
        return verificationRequestService.getVerificationRequestById(id);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public VerificationRequest updateVerificationRequest(
            @PathVariable Long id,
            @RequestBody VerificationRequest request) {
        return verificationRequestService.updateVerificationRequest(id, request);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public void deleteVerificationRequest(@PathVariable Long id) {
        verificationRequestService.deleteVerificationRequest(id);
    }
}
