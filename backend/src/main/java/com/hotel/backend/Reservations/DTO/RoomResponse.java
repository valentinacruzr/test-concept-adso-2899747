package com.hotel.backend.Reservations.DTO;

import lombok.*;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoomResponse {
    private UUID id;
    private String number;
    private Integer floor;
    private String roomTypeName;
    private String status; 
}
