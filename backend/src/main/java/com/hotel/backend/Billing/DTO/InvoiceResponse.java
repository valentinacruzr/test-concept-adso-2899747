package com.hotel.backend.Billing.DTO;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InvoiceResponse {
    private UUID id;
    private String number;
    private LocalDate date;
    private BigDecimal subtotal;
    private BigDecimal taxes;
    private BigDecimal total;
    private String status; // OPEN, ISSUED, VOID

    private UUID reservationId;
    private List<InvoiceItemResponse> items;
}
