package com.awd.trustservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.awd.trustservice.model.ModerationCase;
import com.awd.trustservice.model.enums.StatutCase;
import com.awd.trustservice.service.ModerationCaseService;

import java.util.List;

@RestController
@RequestMapping("/api/trust/moderation/cases")
@RequiredArgsConstructor
public class ModerationCaseController {

    private final ModerationCaseService caseService;

    // GET /api/trust/moderation/cases?statut=OUVERT
    @GetMapping
    public List<ModerationCase> getAll(@RequestParam(required = false) StatutCase statut) {
        return caseService.findAll(statut);
    }

    @GetMapping("/{id}")
    public ModerationCase getById(@PathVariable String id) {
        return caseService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ModerationCase create(@Valid @RequestBody ModerationCase mc) {
        return caseService.create(mc);
    }

    // Valider ou rejeter : { "decision": "VALIDE", "adminId": "...", "commentaireAdmin": "..." }
    @PutMapping("/{id}")
    public ModerationCase update(@PathVariable String id, @RequestBody ModerationCase mc) {
        return caseService.update(id, mc);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        caseService.delete(id);
    }
}
