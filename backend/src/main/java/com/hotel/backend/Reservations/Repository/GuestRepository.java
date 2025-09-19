package com.hotel.backend.Reservations.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotel.backend.Reservations.Model.Guest;

import java.util.Optional;
import java.util.UUID;

public interface GuestRepository extends JpaRepository<Guest, UUID> {
    Optional<Guest> findByEmailIgnoreCase(String email);
}
