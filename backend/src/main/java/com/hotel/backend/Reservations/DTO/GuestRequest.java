package com.hotel.backend.Reservations.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GuestRequest {
    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    @Size(max = 30)
    private String phone;
}
