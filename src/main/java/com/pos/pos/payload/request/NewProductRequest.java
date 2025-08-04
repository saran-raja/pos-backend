package com.pos.pos.payload.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NewProductRequest {
    private String name;
    private Float price;
    private Float mrp;
    private Float discount;
    private String description;
    private String brand;
    private String unit;
    private String hsnCode;
    private String weightUnit;
    private Float weight;
    private String dimensions;
    private Integer minStock;

    private String categoryGuuid;
}
