package com.hotel.backend.Operations.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel.backend.Operations.DTO.EmployeeRequest;
import com.hotel.backend.Operations.Model.Employee;
import com.hotel.backend.Operations.Repository.EmployeeRepository;
import com.hotel.backend.Shared.Exceptions.NotFoundException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository repo;

    public List<Employee> listar() {
        return repo.findAll();
    }

    public Employee buscar(UUID id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Employee not found"));
    }

    @Transactional
    public Employee crear(EmployeeRequest dto) {
        Employee e = new Employee();
        e.setName(dto.getName());
        e.setRole(dto.getRole());
        return repo.save(e);
    }

    @Transactional
    public Employee actualizar(UUID id, EmployeeRequest dto) {
        Employee e = buscar(id);
        e.setName(dto.getName());
        e.setRole(dto.getRole());
        return repo.save(e);
    }

    @Transactional
    public void eliminar(UUID id) {
        repo.delete(buscar(id));
    }
}
