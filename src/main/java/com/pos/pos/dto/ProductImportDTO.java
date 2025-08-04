package com.pos.pos.dto;


public record ProductImportDTO(
        String name,
        String description,
        String brand,
        String category,
        Double price,
        String unit
) {
}
