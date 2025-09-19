package com.hotel.backend.Operations.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
public class CleaningTaskRequest {
    @NotNull
    private UUID roomId;

    @NotNull
    private UUID employeeId;

    @NotNull
    private LocalDate date;

    @NotBlank
    private String type;

    @Size(max = 255)
    private String notes;

    @Pattern(regexp = "^(ASSIGNED|IN_PROGRESS|COMPLETED)$", message = "status must be one of: ASSIGNED, IN_PROGRESS, COMPLETED")
    private String status;
}
