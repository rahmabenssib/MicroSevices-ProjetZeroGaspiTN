package com.awd.trustservice.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/** Un cuisinier qui a accepte la charte (table charter_acceptances). */
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CharterAcceptance {

    private String cookId;
    private Instant acceptedAt;
}
