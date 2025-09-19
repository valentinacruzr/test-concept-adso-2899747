package com.hotel.backend.Operations.DTO;

import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CleaningTaskResponse {
  private UUID id;
  private LocalDate date;
  private String type;
  private String status; // ASSIGNED, IN_PROGRESS, COMPLETED
  private String notes;

  private UUID roomId;
  private String roomNumber;

  private UUID employeeId;
  private String employeeName;
}
