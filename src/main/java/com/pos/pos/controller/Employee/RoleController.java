package com.pos.pos.controller.Employee;

import com.pos.pos.domain.Role;
import com.pos.pos.dto.RoleResponseDTO;
import com.pos.pos.payload.request.RoleRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.persistence.Table;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@Tag(name = "Role")
@RequestMapping("/api/role")

public class RoleController {
    private final EmployeeService employeeService;

    @Operation(summary = "Create new Role")

    @PostMapping("/create-role/{tenantId}")
    public ResponseEntity<CustomResponse<Void>> createRole(@PathVariable("tenantId") String tenantId, @RequestBody RoleRequest roleRequest) {
        CustomResponse<Void> response = employeeService.createRole(tenantId, roleRequest);
        return ResponseEntity.status(response.getStatusCode()).body(response);

    }

    @GetMapping("/get-Role/{tenantId}")
    public ResponseEntity<CustomResponse<List<RoleResponseDTO>>> fetchRolesByCompany(
            @PathVariable("tenantId") String tenantId) {
        CustomResponse<List<RoleResponseDTO>> response = employeeService.fetchRoleByCompany(tenantId);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
}
