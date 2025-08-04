package com.pos.pos.controller.Inventory;

import com.pos.pos.dto.InventoryDTO;
import com.pos.pos.dto.InventoryTransactionDTO;
import com.pos.pos.payload.request.Inventory.InventoryRequest;
import com.pos.pos.payload.request.Inventory.InventoryTransactionRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.service.InventoryService;
import com.pos.pos.service.InventoryTransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Inventory")
@RequestMapping("api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;
    private final InventoryTransactionService inventoryTransactionService;

    @Operation(summary = "Create inventory record for a product")
    @PostMapping("/add-product-inventory/{tenantId}")
    public ResponseEntity<CustomResponse<Void>> createInventory(
            @PathVariable("tenantId") String tenantId,
            @RequestBody InventoryRequest inventoryRequest) {
        CustomResponse<Void> response = inventoryService.createInventory(tenantId, inventoryRequest);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @Operation(summary = "Create new inventory transaction")
    @PostMapping("/add-transaction/{tenantId}")
    public ResponseEntity<CustomResponse<Void>> createTransaction(@PathVariable("tenantId") String tenantId,
            @RequestBody InventoryTransactionRequest inventoryTransactionRequest) {
        CustomResponse<Void> response = inventoryTransactionService.createInventoryTransaction(tenantId,inventoryTransactionRequest);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @Operation(summary = "Get all inventory for a tenant")
    @GetMapping("/get-inventory/{tenantId}")
    public ResponseEntity<CustomResponse<List<InventoryDTO>>> getInventory(
            @PathVariable("tenantId") String tenantId) {
        CustomResponse<List<InventoryDTO>> response = inventoryService.getInventoryByCompany(tenantId);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @Operation(summary = "Get all transactions for a tenant")
    @GetMapping("{tenantId}/get-inventory/transaction")
    public ResponseEntity<CustomResponse<List<InventoryTransactionDTO>>> getInventoryTransactions(
            @PathVariable("tenantId") String tenantId) {
        CustomResponse<List<InventoryTransactionDTO>> response = inventoryTransactionService.getTransactionsByCompany(tenantId);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
}
