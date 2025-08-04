package com.pos.pos.controller;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.Supplier;
import com.pos.pos.dto.SupplierDTO;
import com.pos.pos.payload.request.NewSupplierRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.service.SupplierService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Supplier")

@RequestMapping("api/supplier")
@RequiredArgsConstructor
public class SupplierController {
    private final SupplierService supplierService;

    @Operation(summary = "add new product supplier")
    @PostMapping("/new-supplier/{tenantId}")
    public ResponseEntity<CustomResponse<Void>> newSupplier(@PathVariable("tenantId") String tenantId, @RequestBody NewSupplierRequest newSuplierRequest) {
        CustomResponse<Void> response = supplierService.createSupplier(tenantId, newSuplierRequest);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @Operation(summary = "get supplier details by company")
    @GetMapping("/get-supplier/{tenantId}")
    public ResponseEntity<CustomResponse<List<SupplierDTO>>> supplierByCompany(@PathVariable("tenantId") String tenantId) {
        CustomResponse<List<SupplierDTO>> response = supplierService.findSupplierByCompany(tenantId);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

}