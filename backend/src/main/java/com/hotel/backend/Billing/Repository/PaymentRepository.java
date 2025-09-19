package com.hotel.backend.Billing.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotel.backend.Billing.Model.Payment;

import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {}
