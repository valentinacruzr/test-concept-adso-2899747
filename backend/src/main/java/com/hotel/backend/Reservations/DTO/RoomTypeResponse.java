package com.hotel.backend.Reservations.DTO;

import lombok.*;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoomTypeResponse {
    private UUID id;
    private String name;
    private Integer capacity;
}
