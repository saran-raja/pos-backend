package com.pos.pos.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AllProductDTO {
    private String guuid;
    private Long productId;
    private String name;
    private String description;
    private Float price;
    private String brand;
    private String unit;
    private String category;
    private Boolean isActive;
    private Integer minStock;

}

//    private Long id;
//    private String name;
//    private String brand;
//    private Company company;
//    private String description;
//    private Float price;
//    private Float mrp;
//    private Float discount;
//    private String hsnCode;
//    private String unit; // e.g. kg, pcs, litre
//    private Integer minStock;
//    private Float weight;
//    private String weightUnit;
//    private String dimensions;
//    private ProductCategory category;
//    private Boolean isActive;
//
