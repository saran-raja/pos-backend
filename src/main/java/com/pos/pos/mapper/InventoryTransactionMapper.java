package com.pos.pos.mapper;

import com.pos.pos.domain.*;
import com.pos.pos.dto.InventoryTransactionDTO;
import com.pos.pos.payload.request.Inventory.InventoryTransactionRequest;
import com.pos.pos.repository.EmployeeRepo;
import com.pos.pos.repository.InventoryRepo;
import com.pos.pos.repository.ProductRepo;
import com.pos.pos.utility.TransactionType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class InventoryTransactionMapper {
    private final ProductRepo productRepo;
    private final EmployeeRepo employeeRepo;
    private final InventoryRepo inventoryRepo;

    public InventoryTransaction buildRequestToEntity(int quantity, User user, Product product, TransactionType transactionType) {

        return InventoryTransaction.builder()
                .quantity(quantity)
                .user(user)
                .transactionDate(LocalDateTime.now())
                .transactionType(transactionType)
                .product(product)
                .build();
    }

    public InventoryTransactionDTO toDto(InventoryTransaction transaction) {
        return InventoryTransactionDTO.builder()
                .productName(transaction.getProduct().getName())
                .employeeName(transaction.getUser().getUsername())
                .customerName(
                        transaction.getCustomer() != null
                                ? transaction.getCustomer().getName()
                                : "N/A"
                )
                .supplierName(
                        transaction.getSupplier() != null
                                ? transaction.getSupplier().getName()
                                : null
                )
                .transactionType(transaction.getTransactionType().name())
                .quantity(transaction.getQuantity())
                .transactionDate(transaction.getTransactionDate())
                .build();
    }


}
