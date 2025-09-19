package com.hotel.backend.Reservations.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hotel.backend.Reservations.DTO.RateRequest;
import com.hotel.backend.Reservations.Model.Rate;
import com.hotel.backend.Reservations.Services.RateService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/rates")
@RequiredArgsConstructor
public class RateController {
    private final RateService service;

    @GetMapping
    public List<Rate> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Rate buscar(@PathVariable UUID id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<Rate> crear(@Valid @RequestBody RateRequest dto) {
        return ResponseEntity.status(201).body(service.crear(dto));
    }

    @PutMapping("/{id}")
    public Rate actualizar(@PathVariable UUID id, @Valid @RequestBody RateRequest dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
