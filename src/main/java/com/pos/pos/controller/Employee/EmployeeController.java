package com.pos.pos.controller.Employee;

import com.pos.pos.domain.Employee;
import com.pos.pos.payload.request.EmployeeRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.repository.EmployeeRepo;
import com.pos.pos.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Tag(name = "Employee")

@RequestMapping("/api/employee")
public class EmployeeController {
    private final EmployeeService employeeService;
    @Operation(summary = "add new employee")

    @PostMapping("/add-employee/{tenantId}")
    public ResponseEntity<CustomResponse<Void>>addEmployee(@PathVariable("tenantId") String tenantId, @RequestBody EmployeeRequest employeeRequest){
        CustomResponse<Void> response =employeeService.createEmployee(tenantId,employeeRequest);
                return ResponseEntity.status(response.getStatusCode()).body(response);

    }
}
