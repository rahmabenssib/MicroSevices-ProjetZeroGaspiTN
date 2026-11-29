package tn.esprit.reservationservice.Entity;

import java.time.Instant;
import java.util.UUID;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


@Entity

public class PickupCode {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String code;
    private String qrPayload;
    private Instant validFrom;
    private Instant validUntil;
    private boolean isValid;
    private UUID reservationId;

    public PickupCode(){
    }

    public PickupCode(UUID id, String code, String qrPayload, Instant validFrom, Instant validUntil, boolean isValid, UUID reservationId) {
        this.id = id;
        this.code = code;
        this.qrPayload = qrPayload;
        this.validFrom = validFrom;
        this.validUntil = validUntil;
        this.isValid = isValid;
        this.reservationId = reservationId;
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getQrPayload() {
        return qrPayload;
    }

    public void setQrPayload(String qrPayload) {
        this.qrPayload = qrPayload;
    }

    public Instant getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(Instant validFrom) {
        this.validFrom = validFrom;
    }

    public Instant getValidUntil() {
        return validUntil;
    }

    public void setValidUntil(Instant validUntil) {
        this.validUntil = validUntil;
    }

    public boolean isValid() {
        return isValid;
    }

    public void setValid(boolean valid) {
        isValid = valid;
    }

    public UUID getReservationId() {
        return reservationId;
    }

    public void setReservationId(UUID reservationId) {
        this.reservationId = reservationId;
    }



    public boolean isValidAt(Instant now) {
        return isValid
                && validFrom != null
                && validUntil != null
                && !now.isBefore(validFrom)
                && !now.isAfter(validUntil);
    }

    public void invalidate() {
        this.isValid = false;
    }


}


