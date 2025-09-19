package com.hotel.backend.Billing.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotel.backend.Billing.Model.Invoice;

import java.util.Optional;
import java.util.UUID;

public interface InvoiceRepository extends JpaRepository<Invoice, UUID> {
    Optional<Invoice> findByReservationId(UUID reservationId);
}
