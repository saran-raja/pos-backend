package com.pos.pos.service;

import com.pos.pos.dto.RoleResponseDTO;
import com.pos.pos.payload.request.CustomerRequest;
import com.pos.pos.payload.request.EmployeeRequest;
import com.pos.pos.payload.request.RoleRequest;
import com.pos.pos.payload.response.CustomResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface EmployeeService {
    CustomResponse<Void> createEmployee(String tenantId, EmployeeRequest employeeRequest);

    CustomResponse<Void> createRole(String tenantId, RoleRequest roleRequest);

    //  CustomResponse<> fetchRoleByCompany(String tenantId);
    CustomResponse<List<RoleResponseDTO>> fetchRoleByCompany(String tenantId);
}