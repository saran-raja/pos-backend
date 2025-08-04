package com.pos.pos.controller;

import com.pos.pos.payload.request.SaleRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.service.SaleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "Sale")
@RequestMapping("/api/sale")
@RequiredArgsConstructor
public class SaleController {
    private final SaleService saleService;

    @Operation(summary = "Create new sale")
    @PostMapping("/create-sale/{tenantId}")
    public ResponseEntity<CustomResponse<Void>> createSale(@PathVariable("tenantId") String tenantId, @RequestBody SaleRequest saleRequest) {
        CustomResponse<Void> response = saleService.createSale(saleRequest);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
    
}
