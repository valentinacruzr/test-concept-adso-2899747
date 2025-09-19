package com.hotel.backend.Reservations.DTO;

import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RateResponse {
    private UUID id;
    private String name;
    private String season;
    private BigDecimal pricePerNight;
}
