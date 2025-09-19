package com.hotel.backend.Reservations.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel.backend.Reservations.DTO.RoomTypeRequest;
import com.hotel.backend.Reservations.Model.RoomType;
import com.hotel.backend.Reservations.Repository.RoomTypeRepository;
import com.hotel.backend.Shared.Exceptions.NotFoundException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoomTypeService {
    private final RoomTypeRepository repo;

    public List<RoomType> listar() {
        return repo.findAll();
    }

    public RoomType buscar(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Room type not found"));
    }

    @Transactional
    public RoomType crear(RoomTypeRequest dto) {
        RoomType rt = new RoomType();
        rt.setName(dto.getName());
        rt.setCapacity(dto.getCapacity());
        return repo.save(rt);
    }

    @Transactional
    public RoomType actualizar(UUID id, RoomTypeRequest dto) {
        RoomType rt = buscar(id);
        rt.setName(dto.getName());
        rt.setCapacity(dto.getCapacity()); 
        return repo.save(rt);
    }

    @Transactional
    public void eliminar(UUID id) {
        repo.delete(buscar(id));
    }
}
