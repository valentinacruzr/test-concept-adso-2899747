package com.hotel.backend.Operations.DTO;

import lombok.*;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeResponse {
  private UUID id;
  private String name;
  private String role; // RECEPTION, HOUSEKEEPING, ADMIN
}
