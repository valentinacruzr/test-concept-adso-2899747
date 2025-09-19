package com.hotel.backend.Reservations.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotel.backend.Reservations.Model.Rate;

import java.util.UUID;

public interface RateRepository extends JpaRepository<Rate, UUID> {}
