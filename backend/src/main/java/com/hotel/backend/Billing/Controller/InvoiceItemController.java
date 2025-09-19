package com.hotel.backend.Billing.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hotel.backend.Billing.DTO.InvoiceItemRequest;
import com.hotel.backend.Billing.Model.InvoiceItem;
import com.hotel.backend.Billing.Services.InvoiceItemService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/billing/items")
@RequiredArgsConstructor
public class InvoiceItemController {
    private final InvoiceItemService service;

    @GetMapping
    public List<InvoiceItem> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public InvoiceItem buscar(@PathVariable UUID id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<InvoiceItem> crear(@Valid @RequestBody InvoiceItemRequest dto) {
        return ResponseEntity.status(201).body(service.crear(dto));
    }

    @PutMapping("/{id}")
    public InvoiceItem actualizar(@PathVariable UUID id, @Valid @RequestBody InvoiceItemRequest dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
