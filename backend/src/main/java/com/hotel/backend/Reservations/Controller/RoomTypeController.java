package com.hotel.backend.Reservations.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hotel.backend.Reservations.DTO.RoomTypeRequest;
import com.hotel.backend.Reservations.Model.RoomType;
import com.hotel.backend.Reservations.Services.RoomTypeService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/room-types")
@RequiredArgsConstructor
public class RoomTypeController {
    private final RoomTypeService service;

    @GetMapping
    public List<RoomType> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public RoomType buscar(@PathVariable UUID id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<RoomType> crear(@Valid @RequestBody RoomTypeRequest dto) {
        return ResponseEntity.status(201).body(service.crear(dto));
    }

    @PutMapping("/{id}")
    public RoomType actualizar(@PathVariable UUID id, @Valid @RequestBody RoomTypeRequest dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
