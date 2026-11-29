
package com.awd.catalogservice.entity;

import com.awd.catalogservice.enums.OfferStatus;
import com.awd.catalogservice.enums.OfferType;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "offers")
@Getter
@Setter
@NoArgsConstructor
public class Offer {

    @Id
    private String id;

    @Column(nullable = false)
    private UUID sellerId;

    @Enumerated(EnumType.STRING)
    private OfferType type;

    private String title;

    @Column(length = 1000)
    private String description;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "offer_photos",
            joinColumns = @JoinColumn(name = "offer_id")
    )
    @Column(name = "photo")
    private List<String> photos = new ArrayList<>();

    private BigDecimal originalPrice;

    private BigDecimal price;

    private LocalDateTime preparedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OfferStatus status = OfferStatus.DRAFT;

    @PrePersist
    public void generateId() {
        if (id == null || id.isBlank()) {
            id = UUID.randomUUID().toString();
        }

        if (status == null) {
            status = OfferStatus.DRAFT;
        }
    }

    public void publish() {
        this.status = OfferStatus.PUBLISHED;
    }

    public void close() {
        this.status = OfferStatus.CLOSED;
    }
}
