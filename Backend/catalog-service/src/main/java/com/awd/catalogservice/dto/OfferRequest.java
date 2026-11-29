
package com.awd.catalogservice.dto;

import com.awd.catalogservice.enums.OfferType;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record OfferRequest(

        @NotNull(message = "Seller ID obligatoire")
        UUID sellerId,

        @NotNull(message = "Le type est obligatoire")
        OfferType type,

        @NotBlank(message = "Le titre est obligatoire")
        String title,

        String description,

        List<String> photos,

        @NotNull(message = "Le prix original est obligatoire")
        @DecimalMin(value = "0.01", message = "Le prix original doit être positif")
        BigDecimal originalPrice,

        @NotNull(message = "Le prix est obligatoire")
        @DecimalMin(value = "0.01", message = "Le prix doit être positif")
        BigDecimal price,

        LocalDateTime preparedAt

) {}
