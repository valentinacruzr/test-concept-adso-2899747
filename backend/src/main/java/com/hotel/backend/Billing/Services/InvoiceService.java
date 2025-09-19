package com.hotel.backend.Billing.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel.backend.Billing.DTO.InvoiceRequest;
import com.hotel.backend.Billing.Model.Invoice;
import com.hotel.backend.Billing.Model.Invoice.InvoiceStatus;
import com.hotel.backend.Billing.Repository.InvoiceRepository;
import com.hotel.backend.Reservations.Repository.ReservationRepository;
import com.hotel.backend.Shared.Exceptions.NotFoundException;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InvoiceService {
    private final InvoiceRepository repo;
    private final ReservationRepository reservationRepo;

    public List<Invoice> listar() {
        return repo.findAll();
    }

    public Invoice buscar(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Invoice not found"));
    }

    @Transactional
    public Invoice crear(InvoiceRequest dto) {
        var reservation = reservationRepo.findById(dto.getReservationId())
            .orElseThrow(() -> new NotFoundException("Reservation not found"));

        Invoice inv = new Invoice();
        inv.setNumber("INV-" + System.currentTimeMillis());
        inv.setDate(LocalDate.now());
        inv.setReservation(reservation);
        inv.setStatus(InvoiceStatus.OPEN); // <-- ENUM
        return repo.save(inv);
    }

    @Transactional
    public Invoice actualizar(UUID id, InvoiceRequest dto) {
        Invoice inv = buscar(id);
        var reservation = reservationRepo.findById(dto.getReservationId())
            .orElseThrow(() -> new NotFoundException("Reservation not found"));
        inv.setReservation(reservation);
        return repo.save(inv);
    }

    @Transactional
    public void eliminar(UUID id) {
        repo.delete(buscar(id));
    }
}
