package com.hotel.backend.Operations.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotel.backend.Operations.Model.Employee;

import java.util.UUID;

public interface EmployeeRepository extends JpaRepository<Employee, UUID> {}
