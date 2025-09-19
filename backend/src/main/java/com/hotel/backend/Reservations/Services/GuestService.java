package com.hotel.backend.Reservations.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel.backend.Reservations.DTO.GuestRequest;
import com.hotel.backend.Reservations.Model.Guest;
import com.hotel.backend.Reservations.Repository.GuestRepository;
import com.hotel.backend.Shared.Exceptions.NotFoundException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GuestService {
    private final GuestRepository repo;

    public List<Guest> listar() {
        return repo.findAll();
    }

    public Guest buscar(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Guest not found"));
    }

    @Transactional
    public Guest crear(GuestRequest dto) {
        Guest g = new Guest();
        g.setName(dto.getName());
        g.setEmail(dto.getEmail());
        g.setPhone(dto.getPhone());
        return repo.save(g);
    }

    @Transactional
    public Guest actualizar(UUID id, GuestRequest dto) {
        Guest g = buscar(id);
        g.setName(dto.getName());
        g.setEmail(dto.getEmail());
        g.setPhone(dto.getPhone());
        return repo.save(g);
    }

    @Transactional
    public void eliminar(UUID id) {
        repo.delete(buscar(id));
    }
}
