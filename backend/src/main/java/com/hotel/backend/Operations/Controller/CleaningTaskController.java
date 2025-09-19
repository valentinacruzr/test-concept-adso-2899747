package com.hotel.backend.Operations.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hotel.backend.Operations.DTO.CleaningTaskRequest;
import com.hotel.backend.Operations.Model.CleaningTask;
import com.hotel.backend.Operations.Services.CleaningTaskService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cleaning-tasks")
@RequiredArgsConstructor
public class CleaningTaskController {
    private final CleaningTaskService service;

    @GetMapping
    public List<CleaningTask> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public CleaningTask buscar(@PathVariable UUID id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<CleaningTask> crear(@Valid @RequestBody CleaningTaskRequest dto) {
        return ResponseEntity.status(201).body(service.crear(dto));
    }

    @PutMapping("/{id}")
    public CleaningTask actualizar(@PathVariable UUID id, @Valid @RequestBody CleaningTaskRequest dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
