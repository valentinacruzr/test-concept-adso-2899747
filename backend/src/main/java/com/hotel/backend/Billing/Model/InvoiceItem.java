package com.hotel.backend.Billing.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "invoice_items")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class InvoiceItem {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "invoice_id", nullable = false)
  private Invoice invoice;

  @NotBlank
  @Column(nullable = false)
  private String description;

  @NotNull
  @Column(nullable = false)
  private Integer quantity;

  @NotNull
  @Column(nullable = false, precision = 12, scale = 2)
  private BigDecimal unitPrice;
}
