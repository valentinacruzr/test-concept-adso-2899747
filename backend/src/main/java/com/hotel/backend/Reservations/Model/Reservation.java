package com.hotel.backend.Reservations.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "reservations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 30, unique = true)
    private String code;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "guest_id", nullable = false)
    private Guest guest;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "rate_id", nullable = false)
    private Rate rate;

    @NotNull
    @Column(nullable = false)
    private LocalDate checkIn;

    @NotNull
    @Column(nullable = false)
    private LocalDate checkOut;

    public enum ReservationStatus { PENDING, CONFIRMED, CANCELLED, CHECKED_IN, CHECKED_OUT }
       @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default 
    private ReservationStatus status = ReservationStatus.PENDING;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total;
}
