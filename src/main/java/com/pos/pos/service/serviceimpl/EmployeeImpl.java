package com.pos.pos.service.serviceimpl;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.Employee;
import com.pos.pos.domain.Role;
import com.pos.pos.dto.RoleResponseDTO;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.mapper.EmployeeMapper;
import com.pos.pos.mapper.RoleMapper;
import com.pos.pos.payload.request.EmployeeRequest;
import com.pos.pos.payload.request.RoleRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.repository.CompanyRepo;
import com.pos.pos.repository.EmployeeRepo;
import com.pos.pos.repository.RoleRepository;
import com.pos.pos.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeImpl implements EmployeeService {
    private final EmployeeMapper employeeMapper;
    private final EmployeeRepo employeeRepo;
    private final RoleRepository roleRepo;
    private final CompanyRepo companyRepo;
    private final RoleMapper roleMapper;

    @Override
    public CustomResponse<Void> createEmployee(String tenantId, EmployeeRequest employeeRequest) {
        UUID guuid = UUID.fromString(tenantId);
        Company company = companyRepo.findByGuuid(guuid)
                .orElseThrow(() -> new BadRequestException("", "Invalid tenant ID"));

        Employee employee = employeeMapper.buildRequestToEntity(employeeRequest);
        employee.setCompany(company);
        employeeRepo.save(employee);
        return CustomResponse.success("Employee created successfully");
    }

    @Override
    public CustomResponse<Void> createRole(String tenantId, RoleRequest roleRequest) {
        UUID guuid = UUID.fromString(tenantId);

        Company company = companyRepo.findByGuuid(guuid)
                .orElseThrow(() -> new BadRequestException("", "Invalid tenant ID"));
        Role role = employeeMapper.roleMapper(roleRequest);
        role.setCompany(company);
        roleRepo.save(role);
        return CustomResponse.success("Role Created Successfully");
    }

    @Override
    public CustomResponse<List<RoleResponseDTO>> fetchRoleByCompany(String tenantId) {
        UUID companyUUID = UUID.fromString(tenantId);
        Company company = companyRepo.findByGuuid(companyUUID)
                .orElseThrow(() -> new BadRequestException("Company not found", "COMPANY_NOT_FOUND"));

        List<Role> roles = roleRepo.findByCompany(company);
        List<RoleResponseDTO> responseList = roles.stream()
                .map(roleMapper::toResponse)
                .collect(Collectors.toList());

        return CustomResponse.success("Roles fetched successfully", responseList);

    }
}
