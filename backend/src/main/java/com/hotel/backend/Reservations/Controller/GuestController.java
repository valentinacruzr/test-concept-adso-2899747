package com.hotel.backend.Reservations.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hotel.backend.Reservations.DTO.GuestRequest;
import com.hotel.backend.Reservations.Model.Guest;
import com.hotel.backend.Reservations.Services.GuestService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/guests")
@RequiredArgsConstructor
public class GuestController {
    private final GuestService service;

    @GetMapping
    public List<Guest> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Guest buscar(@PathVariable UUID id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<Guest> crear(@Valid @RequestBody GuestRequest dto) {
        return ResponseEntity.status(201).body(service.crear(dto));
    }

    @PutMapping("/{id}")
    public Guest actualizar(@PathVariable UUID id, @Valid @RequestBody GuestRequest dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
