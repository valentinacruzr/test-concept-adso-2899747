package com.hotel.backend.Billing.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class InvoiceItemRequest {
    @NotNull
    private UUID invoiceId;

    @NotBlank
    private String description;

    @NotNull
    @Positive
    private Integer quantity;

    @NotNull
    @DecimalMin("0.00")
    private BigDecimal unitPrice;
}
