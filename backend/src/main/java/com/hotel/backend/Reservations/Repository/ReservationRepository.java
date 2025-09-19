package com.hotel.backend.Reservations.Repository;

import com.hotel.backend.Reservations.Model.Reservation;
import com.hotel.backend.Reservations.Model.Reservation.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.Collection;
import java.util.UUID;

public interface ReservationRepository extends JpaRepository<Reservation, UUID> {

    @Query("""
       select (count(r) > 0) from Reservation r
       where r.room.id = :roomId
         and r.status in :statuses
         and r.checkIn < :end
         and r.checkOut > :start
    """)
    boolean existsOverlappingReservations(
            UUID roomId,
            Collection<ReservationStatus> statuses,
            LocalDate start,
            LocalDate end
    );
}
