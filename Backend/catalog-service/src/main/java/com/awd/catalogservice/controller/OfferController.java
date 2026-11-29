
package com.awd.catalogservice.controller;

import com.awd.catalogservice.dto.OfferRequest;
import com.awd.catalogservice.dto.OfferResponse;
import com.awd.catalogservice.enums.OfferStatus;
import com.awd.catalogservice.enums.OfferType;
import com.awd.catalogservice.service.OfferService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/offers")
@CrossOrigin(origins = "*")
public class OfferController {

    private final OfferService service;

    public OfferController(OfferService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<OfferResponse> create(
            @Valid @RequestBody OfferRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(request));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<OfferResponse>> findAll() {

        return ResponseEntity.ok(service.findAll());
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<OfferResponse> findById(
            @PathVariable String id) {

        return ResponseEntity.ok(service.findById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<OfferResponse> update(
            @PathVariable String id,
            @Valid @RequestBody OfferRequest request) {

        return ResponseEntity.ok(service.update(id, request));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

    // PUBLISH
    @PatchMapping("/{id}/publish")
    public ResponseEntity<OfferResponse> publish(
            @PathVariable String id) {

        return ResponseEntity.ok(service.publish(id));
    }

    // CLOSE
    @PatchMapping("/{id}/close")
    public ResponseEntity<OfferResponse> close(
            @PathVariable String id) {

        return ResponseEntity.ok(service.close(id));
    }

    // SEARCH BY STATUS
    @GetMapping("/status/{status}")
    public ResponseEntity<List<OfferResponse>> findByStatus(
            @PathVariable OfferStatus status) {

        return ResponseEntity.ok(service.findByStatus(status));
    }

    // SEARCH BY TYPE
    @GetMapping("/type/{type}")
    public ResponseEntity<List<OfferResponse>> findByType(
            @PathVariable OfferType type) {

        return ResponseEntity.ok(service.findByType(type));
    }
}
