package com.hotel.backend.Billing.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotel.backend.Billing.Model.InvoiceItem;

import java.util.UUID;

public interface InvoiceItemRepository extends JpaRepository<InvoiceItem, UUID> {}
