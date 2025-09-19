package com.hotel.backend.Reservations.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel.backend.Reservations.DTO.RateRequest;
import com.hotel.backend.Reservations.Model.Rate;
import com.hotel.backend.Reservations.Repository.RateRepository;
import com.hotel.backend.Shared.Exceptions.NotFoundException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RateService {
    private final RateRepository repo;

    public List<Rate> listar() {
        return repo.findAll();
    }

    public Rate buscar(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Rate not found"));
    }

    @Transactional
    public Rate crear(RateRequest dto) {
        Rate r = new Rate();
        r.setName(dto.getName());
        r.setSeason(dto.getSeason());
        r.setPricePerNight(dto.getPricePerNight());
        return repo.save(r);
    }

    @Transactional
    public Rate actualizar(UUID id, RateRequest dto) {
        Rate r = buscar(id);
        r.setName(dto.getName());
        r.setSeason(dto.getSeason());
        r.setPricePerNight(dto.getPricePerNight());
        return repo.save(r);
    }

    @Transactional
    public void eliminar(UUID id) {
        repo.delete(buscar(id));
    }
}
