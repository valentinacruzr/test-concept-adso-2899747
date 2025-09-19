package com.hotel.backend.Reservations.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomTypeRequest {
  @NotBlank
  private String name;

  @NotNull
  @Min(1)
  private Integer capacity;

  private String description;
}
