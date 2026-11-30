package com.awd.trustservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.awd.trustservice.model.TrustScore;
import com.awd.trustservice.service.TrustScoreService;

import java.util.List;

@RestController
@RequestMapping("/api/trust/scores")
@RequiredArgsConstructor
public class TrustScoreController {

    private final TrustScoreService trustScoreService;

    @GetMapping
    public List<TrustScore> getAll() {
        return trustScoreService.findAll();
    }

    // Recherche par identifiant de l'utilisateur (endpoint du dossier)
    @GetMapping("/{userId}")
    public TrustScore getByUserId(@PathVariable String userId) {
        return trustScoreService.findByUserId(userId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TrustScore create(@Valid @RequestBody TrustScore score) {
        return trustScoreService.create(score);
    }

    // PUT et DELETE utilisent l'id de la ligne en base (pas le userId)
    @PutMapping("/id/{id}")
    public TrustScore update(@PathVariable Long id, @Valid @RequestBody TrustScore score) {
        return trustScoreService.update(id, score);
    }

    @DeleteMapping("/id/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        trustScoreService.delete(id);
    }
}
