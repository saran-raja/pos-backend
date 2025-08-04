package com.pos.pos.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductLowStockDTO {
    private String guuid;
    private Long productId;
    private String name;
    private String description;
    private Float price;
    private String brand;
    private String unit;
    private String categoryName;
    private InventoryDTO inventory;

}


