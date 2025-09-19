package com.hotel.backend.Reservations.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotel.backend.Reservations.Model.RoomType;

import java.util.UUID;

public interface RoomTypeRepository extends JpaRepository<RoomType, UUID> {}
