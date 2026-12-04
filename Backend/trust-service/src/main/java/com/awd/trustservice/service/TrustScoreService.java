package com.awd.trustservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.awd.trustservice.exception.BusinessException;
import com.awd.trustservice.exception.ResourceNotFoundException;
import com.awd.trustservice.model.TrustScore;
import com.awd.trustservice.model.enums.Badge;
import com.awd.trustservice.repository.TrustScoreRepository;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TrustScoreService {

    private final TrustScoreRepository trustScoreRepository;

    public List<TrustScore> findAll() {
        return trustScoreRepository.findAll();
    }

    public TrustScore findById(Long id) {
        return trustScoreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TrustScore", String.valueOf(id)));
    }

    public TrustScore findByUserId(String userId) {
        return trustScoreRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("TrustScore de l'utilisateur", userId));
    }

    public TrustScore create(TrustScore score) {
        if (trustScoreRepository.existsByUserId(score.getUserId())) {
            throw new BusinessException("Un score existe deja pour l'utilisateur " + score.getUserId());
        }
        score.setId(null);
        score.setBadge(badge(score.getScore()));
        score.setUpdatedAt(Instant.now());
        return trustScoreRepository.save(score);
    }

    public TrustScore update(Long id, TrustScore data) {
        TrustScore existing = findById(id);
        existing.setType(data.getType());
        existing.setScore(data.getScore());
        existing.setBadge(badge(data.getScore()));
        existing.setNbAvis(data.getNbAvis());
        existing.setMoyenne(data.getMoyenne());
        existing.setRetraitsHonores(data.getRetraitsHonores());
        existing.setRetraitsPrevus(data.getRetraitsPrevus());
        existing.setNbNoShow(data.getNbNoShow());
        existing.setVerifie(data.isVerifie());
        existing.setUpdatedAt(Instant.now());
        return trustScoreRepository.save(existing);
    }

    public void delete(Long id) {
        trustScoreRepository.delete(findById(id));
    }

    /** Badge selon le score (section 3 du dossier). */
    public Badge badge(int score) {
        if (score >= 80) return Badge.TRES_FIABLE;
        if (score >= 60) return Badge.FIABLE;
        if (score >= 40) return Badge.A_SURVEILLER;
        return Badge.SUSPENDU;
    }
}
