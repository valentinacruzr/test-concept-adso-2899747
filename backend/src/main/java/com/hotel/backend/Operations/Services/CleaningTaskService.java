package com.hotel.backend.Operations.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel.backend.Operations.DTO.CleaningTaskRequest;
import com.hotel.backend.Operations.Model.CleaningTask;
import com.hotel.backend.Operations.Repository.CleaningTaskRepository;
import com.hotel.backend.Operations.Repository.EmployeeRepository;
import com.hotel.backend.Reservations.Repository.RoomRepository;
import com.hotel.backend.Shared.Exceptions.NotFoundException;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CleaningTaskService {
    private final CleaningTaskRepository repo;
    private final EmployeeRepository employeeRepo;
    private final RoomRepository roomRepo;

    public List<CleaningTask> listar() {
        return repo.findAll();
    }

    public CleaningTask buscar(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Cleaning task not found"));
    }

    @Transactional
    public CleaningTask crear(CleaningTaskRequest dto) {
        var room = roomRepo.findById(dto.getRoomId())
            .orElseThrow(() -> new NotFoundException("Room not found"));
        var emp = employeeRepo.findById(dto.getEmployeeId())
            .orElseThrow(() -> new NotFoundException("Employee not found"));

        CleaningTask t = new CleaningTask();
        t.setDate(dto.getDate());
        t.setType(dto.getType());
        t.setNotes(dto.getNotes());
        if (dto.getStatus() != null) {
            t.setStatus(CleaningTask.CleaningTaskStatus.valueOf(dto.getStatus().toUpperCase(Locale.ROOT)));
        }
        t.setRoom(room);
        t.setEmployee(emp);
        return repo.save(t);
    }

    @Transactional
    public CleaningTask actualizar(UUID id, CleaningTaskRequest dto) {
        CleaningTask t = buscar(id);
        var room = roomRepo.findById(dto.getRoomId())
            .orElseThrow(() -> new NotFoundException("Room not found"));
        var emp = employeeRepo.findById(dto.getEmployeeId())
            .orElseThrow(() -> new NotFoundException("Employee not found"));

        t.setDate(dto.getDate());
        t.setType(dto.getType());
        t.setNotes(dto.getNotes());
        if (dto.getStatus() != null) {
            t.setStatus(CleaningTask.CleaningTaskStatus.valueOf(dto.getStatus().toUpperCase(Locale.ROOT)));
        }
        t.setRoom(room);
        t.setEmployee(emp);
        return repo.save(t);
    }

    @Transactional
    public void eliminar(UUID id) {
        repo.delete(buscar(id));
    }
}
