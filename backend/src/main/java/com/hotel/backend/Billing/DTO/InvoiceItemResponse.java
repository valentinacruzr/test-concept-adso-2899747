package com.hotel.backend.Billing.DTO;

import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InvoiceItemResponse {
    private UUID id;
    private String description;
    private Integer quantity;
    private BigDecimal unitPrice;
}
