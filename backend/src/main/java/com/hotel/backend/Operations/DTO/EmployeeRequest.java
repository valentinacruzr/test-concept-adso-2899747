package com.hotel.backend.Operations.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeRequest {
    @NotBlank
    private String name;

    @NotBlank
    @Pattern(regexp = "^(RECEPTION|HOUSEKEEPING|ADMIN)$", message = "role must be one of: RECEPTION, HOUSEKEEPING, ADMIN")
    private String role;
}
