package com.hotel.backend.Reservations.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel.backend.Reservations.DTO.RoomRequest;
import com.hotel.backend.Reservations.Model.Room;
import com.hotel.backend.Reservations.Model.RoomType;
import com.hotel.backend.Reservations.Repository.RoomRepository;
import com.hotel.backend.Reservations.Repository.RoomTypeRepository;
import com.hotel.backend.Shared.Exceptions.NotFoundException;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository repo;
    private final RoomTypeRepository typeRepo;

    public List<Room> listar() {
        return repo.findAll();
    }

    public Room buscar(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Room not found"));
    }

    @Transactional
    public Room crear(RoomRequest dto) {
        RoomType type = typeRepo.findById(dto.getRoomTypeId())
            .orElseThrow(() -> new NotFoundException("Room type not found"));

        Room r = new Room();
        r.setNumber(dto.getNumber());
        r.setFloor(dto.getFloor());
        r.setRoomType(type);
        if (dto.getStatus() != null) {
            r.setStatus(Room.RoomStatus.valueOf(dto.getStatus().toUpperCase(Locale.ROOT)));
        }
        return repo.save(r);
    }

    @Transactional
    public Room actualizar(UUID id, RoomRequest dto) {
        Room r = buscar(id);
        RoomType type = typeRepo.findById(dto.getRoomTypeId())
            .orElseThrow(() -> new NotFoundException("Room type not found"));

        r.setNumber(dto.getNumber());
        r.setFloor(dto.getFloor());
        r.setRoomType(type);
        if (dto.getStatus() != null) {
            r.setStatus(Room.RoomStatus.valueOf(dto.getStatus().toUpperCase(Locale.ROOT)));
        }
        return repo.save(r);
    }

    @Transactional
    public void eliminar(UUID id) {
        repo.delete(buscar(id));
    }
}
