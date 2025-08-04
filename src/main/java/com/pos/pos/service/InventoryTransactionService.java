package com.pos.pos.service;

import com.pos.pos.domain.InventoryTransaction;
import com.pos.pos.dto.InventoryTransactionDTO;
import com.pos.pos.payload.request.Inventory.InventoryTransactionRequest;
import com.pos.pos.payload.response.CustomResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface InventoryTransactionService {
    CustomResponse<Void> createInventoryTransaction(String tenantId, InventoryTransactionRequest inventoryTransactionRequest);

    CustomResponse<List<InventoryTransactionDTO>> getTransactionsByCompany(String tenantId);

}
