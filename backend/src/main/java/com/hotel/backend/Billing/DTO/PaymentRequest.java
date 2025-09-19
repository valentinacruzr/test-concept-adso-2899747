package com.hotel.backend.Billing.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class PaymentRequest {
    @NotNull
    private UUID invoiceId;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal amount;

    @NotBlank
    @Pattern(regexp = "^(CARD|CASH|TRANSFER)$", message = "method must be one of: CARD, CASH, TRANSFER")
    private String method;

    @Size(max = 100)
    private String gatewayReference;
}
