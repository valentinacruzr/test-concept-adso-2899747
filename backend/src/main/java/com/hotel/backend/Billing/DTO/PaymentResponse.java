package com.hotel.backend.Billing.DTO;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaymentResponse {
  private UUID id;
  private LocalDateTime date;
  private BigDecimal amount;
  private String method; // CARD, CASH, TRANSFER
  private String status; // PENDING, APPROVED, REJECTED
  private String gatewayReference;
  private UUID invoiceId;
}
