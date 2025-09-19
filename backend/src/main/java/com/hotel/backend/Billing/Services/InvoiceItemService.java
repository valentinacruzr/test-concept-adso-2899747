package com.hotel.backend.Billing.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel.backend.Billing.DTO.InvoiceItemRequest;
import com.hotel.backend.Billing.Model.Invoice;
import com.hotel.backend.Billing.Model.InvoiceItem;
import com.hotel.backend.Billing.Repository.InvoiceItemRepository;
import com.hotel.backend.Billing.Repository.InvoiceRepository;
import com.hotel.backend.Shared.Exceptions.NotFoundException;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InvoiceItemService {
    private final InvoiceItemRepository repo;
    private final InvoiceRepository invoiceRepo;

    public List<InvoiceItem> listar() {
        return repo.findAll();
    }

    public InvoiceItem buscar(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Invoice item not found"));
    }

    @Transactional
    public InvoiceItem crear(InvoiceItemRequest dto) {
        Invoice inv = invoiceRepo.findById(dto.getInvoiceId())
            .orElseThrow(() -> new NotFoundException("Invoice not found"));

        InvoiceItem item = new InvoiceItem();
        item.setInvoice(inv);
        item.setDescription(dto.getDescription());
        item.setQuantity(dto.getQuantity());
        item.setUnitPrice(dto.getUnitPrice());

        InvoiceItem saved = repo.save(item);
        recalcularTotales(inv);
        return saved;
    }

    @Transactional
    public InvoiceItem actualizar(UUID id, InvoiceItemRequest dto) {
        InvoiceItem item = buscar(id);
        Invoice inv = invoiceRepo.findById(dto.getInvoiceId())
            .orElseThrow(() -> new NotFoundException("Invoice not found"));

        item.setInvoice(inv);
        item.setDescription(dto.getDescription());
        item.setQuantity(dto.getQuantity());
        item.setUnitPrice(dto.getUnitPrice());

        InvoiceItem saved = repo.save(item);
        recalcularTotales(inv);
        return saved;
    }

    @Transactional
    public void eliminar(UUID id) {
        InvoiceItem item = buscar(id);
        Invoice inv = item.getInvoice();
        repo.delete(item);
        recalcularTotales(inv);
    }

    private void recalcularTotales(Invoice inv) {
        // Asegurar que items estén cargados (lazy) dentro de la transacción
        var items = inv.getItems();
        BigDecimal subtotal = items.stream()
            .map(i -> i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        inv.setSubtotal(subtotal);
        inv.setTaxes(subtotal.multiply(new BigDecimal("0.12"))); // IVA 12% (ejemplo)
        inv.setTotal(inv.getSubtotal().add(inv.getTaxes()));
        invoiceRepo.save(inv);
    }
}
