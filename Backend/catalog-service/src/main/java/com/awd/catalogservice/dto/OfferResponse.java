
package com.awd.catalogservice.dto;

import com.awd.catalogservice.enums.OfferStatus;
import com.awd.catalogservice.enums.OfferType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OfferResponse(
        String id,
        UUID sellerId,
        OfferType type,
        String title,
        String description,
        List<String> photos,
        BigDecimal originalPrice,
        BigDecimal price,
        LocalDateTime preparedAt,
        OfferStatus status
) {
}
