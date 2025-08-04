package com.pos.pos.payload.request.Inventory;

import com.pos.pos.utility.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryTransactionRequest {

         private Long productId;
        private UUID employeeId;
    private TransactionType transactionType;
        private Integer quantity;
    private Long supplierId;
    private Long customerId;
    }

