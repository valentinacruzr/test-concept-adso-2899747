package com.hotel.backend.Billing.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hotel.backend.Billing.DTO.InvoiceRequest;
import com.hotel.backend.Billing.Model.Invoice;
import com.hotel.backend.Billing.Services.InvoiceService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/billing/invoices")
@RequiredArgsConstructor
public class InvoiceController {
    private final InvoiceService service;

    @GetMapping
    public List<Invoice> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Invoice buscar(@PathVariable UUID id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<Invoice> crear(@Valid @RequestBody InvoiceRequest dto) {
        return ResponseEntity.status(201).body(service.crear(dto));
    }

    @PutMapping("/{id}")
    public Invoice actualizar(@PathVariable UUID id, @Valid @RequestBody InvoiceRequest dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
