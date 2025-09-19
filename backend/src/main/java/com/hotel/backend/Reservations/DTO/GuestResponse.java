package com.hotel.backend.Reservations.DTO;

import lombok.*;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GuestResponse {
    private UUID id;
    private String name;
    private String email;
    private String phone;
}
