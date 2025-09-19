package com.hotel.backend.Reservations.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hotel.backend.Reservations.DTO.ReservationRequest;
import com.hotel.backend.Reservations.Model.Reservation;
import com.hotel.backend.Reservations.Services.ReservationService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService service;

    @GetMapping
    public List<Reservation> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Reservation buscar(@PathVariable UUID id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<Reservation> crear(@Valid @RequestBody ReservationRequest dto) {
        return ResponseEntity.status(201).body(service.crear(dto));
    }

    @PutMapping("/{id}")
    public Reservation actualizar(@PathVariable UUID id, @Valid @RequestBody ReservationRequest dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
