package com.hotel.backend.Billing.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel.backend.Billing.DTO.PaymentRequest;
import com.hotel.backend.Billing.Model.Invoice;
import com.hotel.backend.Billing.Model.Invoice.InvoiceStatus;
import com.hotel.backend.Billing.Model.Payment;
import com.hotel.backend.Billing.Model.Payment.PaymentMethod;
import com.hotel.backend.Billing.Model.Payment.PaymentStatus;
import com.hotel.backend.Billing.Repository.InvoiceRepository;
import com.hotel.backend.Billing.Repository.PaymentRepository;
import com.hotel.backend.Shared.Exceptions.BusinessException;
import com.hotel.backend.Shared.Exceptions.NotFoundException;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository repo;
    private final InvoiceRepository invoiceRepo;

    public List<Payment> listar() {
        return repo.findAll();
    }

    public Payment buscar(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Payment not found"));
    }

    @Transactional
    public Payment crear(PaymentRequest dto) {
        Invoice inv = invoiceRepo.findById(dto.getInvoiceId())
            .orElseThrow(() -> new NotFoundException("Invoice not found"));

        if (dto.getAmount().compareTo(inv.getTotal()) < 0)
            throw new BusinessException("Amount is less than invoice total");

        Payment p = new Payment();
        p.setInvoice(inv);
        p.setAmount(dto.getAmount());
        p.setMethod(PaymentMethod.valueOf(dto.getMethod().toUpperCase(Locale.ROOT)));
        p.setGatewayReference(dto.getGatewayReference());
        p.setStatus(PaymentStatus.APPROVED);
        inv.setStatus(InvoiceStatus.ISSUED);
        return repo.save(p);
    }

    @Transactional
    public Payment actualizar(UUID id, PaymentRequest dto) {
        Payment p = buscar(id);
        Invoice inv = invoiceRepo.findById(dto.getInvoiceId())
            .orElseThrow(() -> new NotFoundException("Invoice not found"));

        if (dto.getAmount().compareTo(inv.getTotal()) < 0)
            throw new BusinessException("Amount is less than invoice total");

        p.setInvoice(inv);
        p.setAmount(dto.getAmount());
        p.setMethod(PaymentMethod.valueOf(dto.getMethod().toUpperCase(Locale.ROOT)));
        p.setGatewayReference(dto.getGatewayReference());
        p.setStatus(PaymentStatus.APPROVED);
        inv.setStatus(InvoiceStatus.ISSUED);
        return repo.save(p);
    }

    @Transactional
    public void eliminar(UUID id) {
        repo.delete(buscar(id));
    }
}
