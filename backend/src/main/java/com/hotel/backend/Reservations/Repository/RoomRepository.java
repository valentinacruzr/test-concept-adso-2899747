package com.hotel.backend.Reservations.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotel.backend.Reservations.Model.Room;

import java.util.UUID;

public interface RoomRepository extends JpaRepository<Room, UUID> {}
