package com.hotel.backend.Reservations.DTO;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class RateRequest {
  @NotBlank
  private String name;

  @NotBlank
  private String season;

  @NotNull
  @DecimalMin("0.00")
  private BigDecimal pricePerNight;
}
