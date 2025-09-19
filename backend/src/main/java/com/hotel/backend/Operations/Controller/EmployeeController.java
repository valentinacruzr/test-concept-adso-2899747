package com.hotel.backend.Operations.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hotel.backend.Operations.DTO.EmployeeRequest;
import com.hotel.backend.Operations.Model.Employee;
import com.hotel.backend.Operations.Services.EmployeeService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService service;

    @GetMapping
    public List<Employee> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Employee buscar(@PathVariable UUID id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<Employee> crear(@Valid @RequestBody EmployeeRequest dto) {
        return ResponseEntity.status(201).body(service.crear(dto));
    }

    @PutMapping("/{id}")
    public Employee actualizar(@PathVariable UUID id, @Valid @RequestBody EmployeeRequest dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
