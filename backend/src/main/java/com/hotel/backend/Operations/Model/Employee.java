package com.hotel.backend.Operations.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "employees")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Employee {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @NotBlank
  @Column(nullable = false)
  private String name;

  /** Rol simple como cadena según el diagrama (RECEPTION/HOUSEKEEPING/ADMIN) */
  @NotBlank
  @Column(nullable = false, length = 20)
  private String role;
}
