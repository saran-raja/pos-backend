package com.pos.pos.controller;

import com.pos.pos.domain.Company;
import com.pos.pos.dto.CompanyResponseDTO;
import com.pos.pos.dto.CompanyValidationDTO;
import com.pos.pos.payload.request.CompanyRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.service.CompanyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Company")
@RequestMapping("api/company")
public class CompanyController {
    private final CompanyService companyService;

    @PreAuthorize("hasRole('ROLE_ROOT_ADMIN')")
    @Operation(summary = "create new company")
    @PostMapping("/create-company")
    public ResponseEntity<CustomResponse<Company>> createCompany(@RequestBody CompanyRequest companyRequest) {
        CustomResponse<Company> response = companyService.createCompany(companyRequest);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @PreAuthorize("hasRole('ROLE_ROOT_ADMIN')")
    @Operation(summary = "get all company details")
    @GetMapping("/get-all-company")
    public ResponseEntity<CustomResponse<List<CompanyResponseDTO>>> getAllCompany() {
        CustomResponse<List<CompanyResponseDTO>> response = companyService.getAllCompanyDetails();
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @Operation(summary = "check the company exists by company id")
    @GetMapping("/validate-company")
    public ResponseEntity<CustomResponse<CompanyValidationDTO>> checkcompanyExists(@RequestParam("companyCode") String companyCode) {
        CustomResponse<CompanyValidationDTO> response = companyService.validateCompany(companyCode);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
}
