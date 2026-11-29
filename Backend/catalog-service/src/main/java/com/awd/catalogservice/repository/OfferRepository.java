
package com.awd.catalogservice.repository;

import com.awd.catalogservice.entity.Offer;
import com.awd.catalogservice.enums.OfferStatus;
import com.awd.catalogservice.enums.OfferType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OfferRepository extends JpaRepository<Offer, String> {

    List<Offer> findByStatus(OfferStatus status);

    List<Offer> findByType(OfferType type);
}
