package com.pos.pos.service.serviceimpl;

import com.pos.pos.domain.Company;
import com.pos.pos.domain.Inventory;
import com.pos.pos.dto.InventoryDTO;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.mapper.InventoryMapper;
import com.pos.pos.payload.request.Inventory.InventoryRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.repository.CompanyRepo;
import com.pos.pos.repository.InventoryRepo;
import com.pos.pos.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InventoryImpl implements InventoryService {
    private final InventoryMapper inventoryMapper;
    private final InventoryRepo inventoryRepo;
    private final CompanyRepo companyRepo;

    @Override
    public CustomResponse<Void> createInventory(String tenantId, InventoryRequest inventoryRequest) {
        UUID guuid = UUID.fromString(tenantId);

        Company company = companyRepo.findByGuuid(guuid)
                .orElseThrow(() -> new BadRequestException("", "Invalid tenant ID"));
        Inventory inventory = inventoryMapper.buildRequestToEntity(inventoryRequest);
        inventory.setCompany(company);
        inventoryRepo.save(inventory);

        return CustomResponse.success("Inventory created successfully");
    }

    @Override
    public CustomResponse<List<InventoryDTO>> getInventoryByCompany(String tenantId) {
        UUID tenantUUID = UUID.fromString(tenantId);
        Company company = companyRepo.findByGuuid(tenantUUID)
                .orElseThrow(() -> new BadRequestException("COMPANY_NOT_FOUND", "Invalid tenant ID"));

        List<Inventory> inventories = inventoryRepo.findAllByCompany(company);

        List<InventoryDTO> responseList = inventories.stream()
                .map(inventoryMapper::inventorytoDto)
                .toList();

        return CustomResponse.success("Inventory fetched successfully", responseList);
    }

}
