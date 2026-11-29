
package com.awd.catalogservice.service;

import com.awd.catalogservice.dto.OfferRequest;
import com.awd.catalogservice.dto.OfferResponse;
import com.awd.catalogservice.entity.Offer;
import com.awd.catalogservice.enums.OfferStatus;
import com.awd.catalogservice.enums.OfferType;
import com.awd.catalogservice.exception.ResourceNotFoundException;
import com.awd.catalogservice.repository.OfferRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OfferService {

    private final OfferRepository repository;

    public OfferService(OfferRepository repository) {
        this.repository = repository;
    }

    // Convertir Entity vers DTO
    private OfferResponse toResponse(Offer offer) {
        return new OfferResponse(
                offer.getId(),
                offer.getSellerId(),
                offer.getType(),
                offer.getTitle(),
                offer.getDescription(),
                offer.getPhotos(),
                offer.getOriginalPrice(),
                offer.getPrice(),
                offer.getPreparedAt(),
                offer.getStatus()
        );
    }

    // Remplir les informations de l'offre
    private void updateOffer(Offer offer, OfferRequest request) {

        if (request.price().compareTo(request.originalPrice()) > 0) {
            throw new IllegalStateException(
                    "Le prix de vente ne peut pas dépasser le prix original"
            );
        }

        offer.setSellerId(request.sellerId());
        offer.setType(request.type());
        offer.setTitle(request.title());
        offer.setDescription(request.description());
        offer.setPhotos(
                request.photos() == null ? List.of() : request.photos()
        );
        offer.setOriginalPrice(request.originalPrice());
        offer.setPrice(request.price());
        offer.setPreparedAt(request.preparedAt());
    }

    // CREATE
    public OfferResponse create(OfferRequest request) {

        Offer offer = new Offer();

        updateOffer(offer, request);
        offer.setStatus(OfferStatus.DRAFT);

        return toResponse(repository.save(offer));
    }

    // READ ALL
    public List<OfferResponse> findAll() {

        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // READ BY ID
    public OfferResponse findById(String id) {

        Offer offer = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Offre introuvable : " + id
                        )
                );

        return toResponse(offer);
    }

    // UPDATE
    @Transactional
    public OfferResponse update(String id, OfferRequest request) {

        Offer offer = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Offre introuvable : " + id
                        )
                );

        if (offer.getStatus() != OfferStatus.DRAFT) {
            throw new IllegalStateException(
                    "Seules les offres DRAFT peuvent être modifiées"
            );
        }

        updateOffer(offer, request);

        return toResponse(offer);
    }

    // DELETE
    public void delete(String id) {

        Offer offer = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Offre introuvable : " + id
                        )
                );

        repository.delete(offer);
    }

    // PUBLISH
    @Transactional
    public OfferResponse publish(String id) {

        Offer offer = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Offre introuvable : " + id
                        )
                );

        if (offer.getStatus() != OfferStatus.DRAFT) {
            throw new IllegalStateException(
                    "Seule une offre DRAFT peut être publiée"
            );
        }

        if (offer.getSellerId() == null ||
                offer.getType() == null ||
                offer.getTitle() == null ||
                offer.getTitle().isBlank() ||
                offer.getPrice() == null ||
                offer.getOriginalPrice() == null ||
                offer.getPrice().signum() <= 0 ||
                offer.getOriginalPrice().signum() <= 0 ||
                offer.getPrice().compareTo(offer.getOriginalPrice()) > 0) {

            throw new IllegalStateException(
                    "Informations obligatoires invalides pour publier l'offre"
            );
        }

        offer.publish();

        return toResponse(offer);
    }

    // CLOSE
    @Transactional
    public OfferResponse close(String id) {

        Offer offer = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Offre introuvable : " + id
                        )
                );

        if (offer.getStatus() != OfferStatus.PUBLISHED) {
            throw new IllegalStateException(
                    "Seule une offre publiée peut être fermée"
            );
        }

        offer.close();

        return toResponse(offer);
    }

    // SEARCH BY STATUS
    public List<OfferResponse> findByStatus(OfferStatus status) {

        return repository.findByStatus(status)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // SEARCH BY TYPE
    public List<OfferResponse> findByType(OfferType type) {

        return repository.findByType(type)
                .stream()
                .map(this::toResponse)
                .toList();
    }
}
