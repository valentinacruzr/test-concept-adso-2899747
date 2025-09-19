package com.hotel.backend.Reservations.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class RoomRequest {
    @NotBlank
    private String number;

    @NotNull
    private Integer floor;

    @NotNull
    private UUID roomTypeId;

    
    @Pattern(regexp = "^(AVAILABLE|OCCUPIED|CLEANING|MAINTENANCE|BLOCKED)$", message = "status must be one of: AVAILABLE, OCCUPIED, CLEANING, MAINTENANCE, BLOCKED")
    private String status;
}
