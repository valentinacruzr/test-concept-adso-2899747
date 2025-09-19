package com.hotel.backend.Reservations.DTO;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReservationResponse {
  private UUID id;
  private String code;

  private UUID guestId;
  private String guestName;
  private String guestEmail;

  private UUID roomId;
  private String roomNumber;

  private UUID rateId;
  private String rateName;

  private LocalDate checkIn;
  private LocalDate checkOut;

  private String status; // PENDING, CONFIRMED, CANCELLED, CHECKED_IN, CHECKED_OUT
  private BigDecimal total;

  private UUID invoiceId; // null si aún no existe factura
}
