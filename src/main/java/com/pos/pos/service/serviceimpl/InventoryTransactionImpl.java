package com.pos.pos.service.serviceimpl;

import com.pos.pos.domain.*;
import com.pos.pos.dto.InventoryTransactionDTO;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.mapper.InventoryTransactionMapper;
import com.pos.pos.payload.request.Inventory.InventoryTransactionRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.repository.*;
import com.pos.pos.service.InventoryTransactionService;
import com.pos.pos.utility.TransactionType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InventoryTransactionImpl implements InventoryTransactionService {
    private final InventoryTransactionMapper inventoryTransactionMapper;
    private final InventoryTransactionRepo inventoryTransactionRepo;
    private final EmployeeRepo employeeRepo;
    private final ProductRepo productRepo;
    private final InventoryRepo inventoryRepo;
    private final CompanyRepo companyRepo;
    private final UserRepository userRepository;
    private final SupplierRepo supplierRepo;

    @Override
    public CustomResponse<Void> createInventoryTransaction(String tenantId, InventoryTransactionRequest request) {
        UUID tenantUUID = UUID.fromString(tenantId);
        Company company = companyRepo.findByGuuid(tenantUUID)
                .orElseThrow(() -> new BadRequestException("COMPANY_NOT_FOUND", "Invalid tenant ID"));
        User user = userRepository.findByGuuid(request.getEmployeeId())
                .orElseThrow(() -> new BadRequestException("", "Employee not found"));

        Supplier supplier = supplierRepo.findById(request.getSupplierId())
                .orElseThrow(() -> new BadRequestException("Supplier not found", "Supplier not found"));

//        Employee employee= employeeRepo.findByGuuid(request.getEmployeeId())
//                .orElseThrow(()->new BadRequestException("","Employee not found"));

        Product product = productRepo.findById(request.getProductId())
                .orElseThrow(() -> new BadRequestException("", "product not found"));

        Inventory inventory = inventoryRepo.findByProduct_Id(request.getProductId())
                .orElseThrow(() -> new BadRequestException("", "stock not found"));

        int updatedStock = inventory.getQuantityInStock() + request.getQuantity();
        inventory.setQuantityInStock(updatedStock);
        inventory.setLastRestocked(LocalDateTime.now());
        inventory.setCompany(company);
        inventoryRepo.save(inventory);
        String transactionType = "IN";
        InventoryTransaction inventoryTransaction = inventoryTransactionMapper.buildRequestToEntity(request.getQuantity(), user, product, TransactionType.RESTOCK);
        inventoryTransaction.setCompany(company);
        inventoryTransaction.setSupplier(supplier);
        inventoryTransactionRepo.save(inventoryTransaction);
        return CustomResponse.success("inventory transaction created successfully");
    }


    @Override
    public CustomResponse<List<InventoryTransactionDTO>> getTransactionsByCompany(String tenantId) {
        UUID tenantUUID = UUID.fromString(tenantId);
        Company company = companyRepo.findByGuuid(tenantUUID)
                .orElseThrow(() -> new BadRequestException("COMPANY_NOT_FOUND", "Invalid tenant ID"));

        List<InventoryTransaction> transactions = inventoryTransactionRepo.findByProduct_Company(company);

        List<InventoryTransactionDTO> responseList = transactions.stream()
                .map(inventoryTransactionMapper::toDto)
                .toList();

        return CustomResponse.success("Inventory transactions fetched successfully", responseList);
    }


}
