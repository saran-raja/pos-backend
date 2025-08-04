package com.pos.pos.repository;

import com.pos.pos.domain.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {
    @Override
    Optional<Employee> findById(Long id);

    Optional<Employee> findByGuuid(UUID guuid);


}