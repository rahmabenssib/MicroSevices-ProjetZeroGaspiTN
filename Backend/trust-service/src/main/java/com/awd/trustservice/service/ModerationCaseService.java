package com.awd.trustservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.awd.trustservice.exception.ResourceNotFoundException;
import com.awd.trustservice.model.ModerationCase;
import com.awd.trustservice.model.enums.Priorite;
import com.awd.trustservice.model.enums.StatutCase;
import com.awd.trustservice.repository.ModerationCaseRepository;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ModerationCaseService {

    private final ModerationCaseRepository caseRepository;

    public List<ModerationCase> findAll(StatutCase statut) {
        return statut == null ? caseRepository.findAll() : caseRepository.findByStatut(statut);
    }

    public ModerationCase findById(Long id) {
        return caseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ModerationCase", String.valueOf(id)));
    }

    public ModerationCase create(ModerationCase mc) {
        mc.setId(null);
        mc.setStatut(StatutCase.OUVERT);
        if (mc.getReportIds() == null) mc.setReportIds(new java.util.ArrayList<>());
        // 3 signalements ou plus -> priorite haute
        mc.setPriorite(mc.getReportIds().size() >= 3 ? Priorite.HAUTE : Priorite.NORMALE);
        return caseRepository.save(mc);
    }

    /** L'administrateur rend sa decision : le dossier passe a TRAITE. */
    public ModerationCase update(Long id, ModerationCase data) {
        ModerationCase existing = findById(id);
        if (data.getReportIds() != null) existing.setReportIds(data.getReportIds());
        if (data.getPriorite() != null) existing.setPriorite(data.getPriorite());
        existing.setAdminId(data.getAdminId());
        existing.setCommentaireAdmin(data.getCommentaireAdmin());
        if (data.getDecision() != null) {
            existing.setDecision(data.getDecision());
            existing.setStatut(StatutCase.TRAITE);
            existing.setClosedAt(Instant.now());
        }
        return caseRepository.save(existing);
    }

    public void delete(Long id) {
        caseRepository.delete(findById(id));
    }
}
