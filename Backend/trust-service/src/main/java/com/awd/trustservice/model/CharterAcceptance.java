package com.awd.trustservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/** Sous-document de HygieneCharter : un cuisinier qui a accepte la charte. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CharterAcceptance {

    private String cookId;
    private Instant acceptedAt;
}
