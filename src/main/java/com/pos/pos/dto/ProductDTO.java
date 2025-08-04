package com.pos.pos.dto;

import com.pos.pos.domain.ProductCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
 private String guuid;
 private Long productId;
 private String name;
 private String description;
 private Float price;
 private String brand;
 private String unit;
 private ProductCategory category;
 }
