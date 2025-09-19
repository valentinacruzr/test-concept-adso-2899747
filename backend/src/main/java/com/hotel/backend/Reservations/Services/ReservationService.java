package com.hotel.backend.Reservations.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel.backend.Reservations.DTO.ReservationRequest;
import com.hotel.backend.Reservations.Model.*;
import com.hotel.backend.Reservations.Model.Reservation.ReservationStatus;
import com.hotel.backend.Reservations.Repository.*;
import com.hotel.backend.Shared.Exceptions.NotFoundException;
import com.hotel.backend.Shared.Exceptions.BusinessException;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReservationService {
    private final ReservationRepository repo;
    private final GuestRepository guestRepo;
    private final RoomRepository roomRepo;
    private final RateRepository rateRepo;

    public List<Reservation> listar() {
        return repo.findAll();
    }

    public Reservation buscar(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Reservation not found"));
    }

    @Transactional
    public Reservation crear(ReservationRequest dto) {
        if (!dto.getCheckOut().isAfter(dto.getCheckIn()))
            throw new BusinessException("checkOut must be after checkIn");

        Guest guest = guestRepo.findById(dto.getGuestId())
            .orElseThrow(() -> new NotFoundException("Guest not found"));
        Room room = roomRepo.findById(dto.getRoomId())
            .orElseThrow(() -> new NotFoundException("Room not found"));
        Rate rate = rateRepo.findById(dto.getRateId())
            .orElseThrow(() -> new NotFoundException("Rate not found"));

        boolean overlap = repo.existsOverlappingReservations(
            room.getId(),
            List.of(ReservationStatus.PENDING, ReservationStatus.CONFIRMED, ReservationStatus.CHECKED_IN),
            dto.getCheckIn(), dto.getCheckOut()
        );
        if (overlap) throw new BusinessException("Room not available for selected dates");

        long nights = ChronoUnit.DAYS.between(dto.getCheckIn(), dto.getCheckOut());
        BigDecimal total = rate.getPricePerNight().multiply(BigDecimal.valueOf(nights));

        Reservation r = new Reservation();
        r.setCode("RES-" + System.currentTimeMillis());
        r.setGuest(guest);
        r.setRoom(room);
        r.setRate(rate);
        r.setCheckIn(dto.getCheckIn());
        r.setCheckOut(dto.getCheckOut());
        r.setStatus(ReservationStatus.PENDING); // <-- ENUM, no String
        r.setTotal(total);
        return repo.save(r);
    }

    @Transactional
    public Reservation actualizar(UUID id, ReservationRequest dto) {
        Reservation r = buscar(id);

        if (!dto.getCheckOut().isAfter(dto.getCheckIn()))
            throw new BusinessException("checkOut must be after checkIn");

        Guest guest = guestRepo.findById(dto.getGuestId())
            .orElseThrow(() -> new NotFoundException("Guest not found"));
        Room room = roomRepo.findById(dto.getRoomId())
            .orElseThrow(() -> new NotFoundException("Room not found"));
        Rate rate = rateRepo.findById(dto.getRateId())
            .orElseThrow(() -> new NotFoundException("Rate not found"));

        boolean overlap = repo.existsOverlappingReservations(
            room.getId(),
            List.of(ReservationStatus.PENDING, ReservationStatus.CONFIRMED, ReservationStatus.CHECKED_IN),
            dto.getCheckIn(), dto.getCheckOut()
        );
        if (overlap) throw new BusinessException("Room not available for selected dates");

        long nights = ChronoUnit.DAYS.between(dto.getCheckIn(), dto.getCheckOut());
        BigDecimal total = rate.getPricePerNight().multiply(BigDecimal.valueOf(nights));

        r.setGuest(guest);
        r.setRoom(room);
        r.setRate(rate);
        r.setCheckIn(dto.getCheckIn());
        r.setCheckOut(dto.getCheckOut());
        r.setTotal(total);
        return repo.save(r);
    }

    @Transactional
    public void eliminar(UUID id) {
        repo.delete(buscar(id));
    }
}
