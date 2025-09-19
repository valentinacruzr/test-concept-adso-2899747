package com.hotel.backend.Reservations.DTO;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class ReservationRequest {
  @NotNull
  private UUID guestId;

  @NotNull
  private UUID roomId;

  @NotNull
  private UUID rateId;

  @NotNull
  @FutureOrPresent
  private LocalDate checkIn;

  @NotNull
  @Future
  private LocalDate checkOut;
}
