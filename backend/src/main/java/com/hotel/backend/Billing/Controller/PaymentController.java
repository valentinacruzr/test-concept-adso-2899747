package com.hotel.backend.Billing.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hotel.backend.Billing.DTO.PaymentRequest;
import com.hotel.backend.Billing.Model.Payment;
import com.hotel.backend.Billing.Services.PaymentService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/billing/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService service;

    @GetMapping
    public List<Payment> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Payment buscar(@PathVariable UUID id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<Payment> crear(@Valid @RequestBody PaymentRequest dto) {
        return ResponseEntity.status(201).body(service.crear(dto));
    }

    @PutMapping("/{id}")
    public Payment actualizar(@PathVariable UUID id, @Valid @RequestBody PaymentRequest dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
