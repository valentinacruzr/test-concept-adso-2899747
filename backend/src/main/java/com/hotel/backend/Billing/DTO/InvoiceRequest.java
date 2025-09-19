package com.hotel.backend.Billing.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class InvoiceRequest {
    @NotNull
    private UUID reservationId;
}
