package com.pos.pos.mapper;

import com.pos.pos.domain.Inventory;
import com.pos.pos.dto.InventoryDTO;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.payload.request.Inventory.InventoryRequest;
import com.pos.pos.repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class InventoryMapper {
    private final ProductRepo productRepo;

    public Inventory buildRequestToEntity(InventoryRequest request) {
        return Inventory.builder()
                .product(productRepo.findById(request.getProduct())
                        .orElseThrow(() -> new BadRequestException("Product not found", "Product not found"))
                )
                .lastRestocked(LocalDateTime.now())
                .quantityInStock(request.getQuantityInStock())
                .build();
    }

    public InventoryDTO inventorytoDto(Inventory request) {
        return InventoryDTO.builder()
                .productName(request.getProduct().getName())
                .lastRestocked(request.getLastRestocked())
                .quantityInStock(request.getQuantityInStock())
                .minStock(request.getProduct().getMinStock())
                .build();
    }

}



