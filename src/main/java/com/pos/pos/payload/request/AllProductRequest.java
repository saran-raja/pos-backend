package com.pos.pos.payload.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AllProductRequest {
    @NotNull
    private UUID productGuuid;
    private Long productId;
    private String name;
    private Float price;
    private String description;
    private String brand;
    private String unit;
    private Long categoryId;

}
