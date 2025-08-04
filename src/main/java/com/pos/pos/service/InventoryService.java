package com.pos.pos.service;

import com.pos.pos.dto.InventoryDTO;
import com.pos.pos.payload.request.Inventory.InventoryRequest;
import com.pos.pos.payload.response.CustomResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface InventoryService {

    CustomResponse<Void> createInventory(String tenantId, InventoryRequest inventoryRequest);

    CustomResponse<List<InventoryDTO>> getInventoryByCompany(String tenantId);
}
