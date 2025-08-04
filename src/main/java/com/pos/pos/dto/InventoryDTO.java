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
public class InventoryDTO {
    private String productName;
    private Integer quantityInStock;
    private LocalDateTime lastRestocked;
    private Integer minStock;
}
//private Long id;
//
//private Product product;
//
//private Company company;
//
//private Integer quantityInStock;
//
//private LocalDateTime lastRestocked;



