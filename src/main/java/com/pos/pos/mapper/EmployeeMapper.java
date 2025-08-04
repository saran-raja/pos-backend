package com.pos.pos.mapper;

import com.pos.pos.domain.Employee;
import com.pos.pos.domain.Role;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.payload.request.EmployeeRequest;
import com.pos.pos.payload.request.RoleRequest;
import com.pos.pos.repository.EmployeeRepo;
import com.pos.pos.repository.RoleRepository;
import jakarta.persistence.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmployeeMapper {
    private final EmployeeRepo employeeRepo;
    private final RoleRepository roleRepo;

    public Employee buildRequestToEntity(EmployeeRequest request) {
        return Employee.builder()
                .name(request.getName())
                .role(roleRepo.findById(request.getRoleId())
                        .orElseThrow(() -> new BadRequestException("", "invalid role"))
                )
                .salary(request.getSalary())
                .contactInfo(request.getContactInfo())
                .build();
    }

    public Role roleMapper(RoleRequest request) {
        return Role.builder()
                .roleName(request.getRoleName())
                .description(request.getDescription())
                .build();
    }
}