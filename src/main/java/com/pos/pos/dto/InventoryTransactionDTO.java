package com.pos.pos.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InventoryTransactionDTO {
    private String productName;
    private String employeeName;
    private String customerName;
    private String supplierName;
    private String transactionType;
    private Integer quantity;
    private LocalDateTime transactionDate;
}
