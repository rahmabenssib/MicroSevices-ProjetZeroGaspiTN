package com.awd.trustservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.awd.trustservice.exception.ResourceNotFoundException;
import com.awd.trustservice.model.CharterAcceptance;
import com.awd.trustservice.model.HygieneCharter;
import com.awd.trustservice.repository.HygieneCharterRepository;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HygieneCharterService {

    private final HygieneCharterRepository charterRepository;

    // ---------- CRUD ----------

    public List<HygieneCharter> findAll() {
        return charterRepository.findAll();
    }

    public HygieneCharter findById(Long id) {
        return charterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("HygieneCharter", String.valueOf(id)));
    }

    public HygieneCharter create(HygieneCharter charter) {
        charter.setId(null);
        if (charter.getAcceptations() == null) charter.setAcceptations(new java.util.ArrayList<>());
        return charterRepository.save(charter);
    }

    public HygieneCharter update(Long id, HygieneCharter data) {
        HygieneCharter existing = findById(id);
        existing.setVersion(data.getVersion());
        existing.setRegles(data.getRegles());
        existing.setDateEffet(data.getDateEffet());
        return charterRepository.save(existing);
    }

    public void delete(Long id) {
        charterRepository.delete(findById(id));
    }

    // ---------- Fonctions utilisees par les cuisiniers et catalog-service ----------

    public HygieneCharter current() {
        return charterRepository.findFirstByOrderByDateEffetDesc()
                .orElseThrow(() -> new ResourceNotFoundException("HygieneCharter", "courante"));
    }

    public HygieneCharter accept(String cookId) {
        HygieneCharter charter = current();
        if (!hasAccepted(charter, cookId)) {
            charter.getAcceptations().add(new CharterAcceptance(cookId, Instant.now()));
            charter = charterRepository.save(charter);
        }
        return charter;
    }

    public boolean hasAcceptedCurrent(String cookId) {
        return hasAccepted(current(), cookId);
    }

    private boolean hasAccepted(HygieneCharter charter, String cookId) {
        return charter.getAcceptations().stream()
                .anyMatch(a -> a.getCookId().equals(cookId));
    }
}
