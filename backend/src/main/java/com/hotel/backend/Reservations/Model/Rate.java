package com.hotel.backend.Reservations.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "rates")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Rate {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @NotBlank
  @Column(nullable = false, unique = true)
  private String name;

  @NotBlank
  @Column(nullable = false)
  private String season;

  @DecimalMin("0.00")
  @Column(nullable = false, precision = 10, scale = 2)
  private BigDecimal pricePerNight;
}
