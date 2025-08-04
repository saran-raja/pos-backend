package com.pos.pos.mapper;

import com.pos.pos.domain.Inventory;
import com.pos.pos.domain.Product;
import com.pos.pos.domain.ProductCategory;
import com.pos.pos.dto.AllProductDTO;
import com.pos.pos.dto.ProductCatogegoryDTO;
import com.pos.pos.dto.ProductDTO;
import com.pos.pos.dto.ProductLowStockDTO;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.payload.request.NewProductRequest;
import com.pos.pos.payload.request.ProductCategoryRequest;
import com.pos.pos.repository.InventoryRepo;
import com.pos.pos.repository.ProductCategoryRepo;
import com.pos.pos.repository.SupplierRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProductMapper {
    private final ProductCategoryRepo productCategoryRepo;
    private final SupplierRepo supplierRepo;
    private final InventoryRepo inventoryRepo;
    private final InventoryMapper inventoryMapper;

    public ProductCategory buildRequestToEntity(ProductCategoryRequest request) {
        return ProductCategory.builder()
                .categoryName(request.getCategoryName())
                .build();
    }

    public ProductCatogegoryDTO buildEntityToDTO(ProductCategory productCategory) {
        return ProductCatogegoryDTO.builder()
                .categoryName(productCategory.getCategoryName())
                .guuid(productCategory.getGuuid().toString())
                .build();
    }

    public Product buildRequestToEntity(NewProductRequest request) {
        return Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .mrp(request.getMrp())
                .discount(request.getDiscount())
                .brand(request.getBrand())
                .unit(request.getUnit())
                .hsnCode(request.getHsnCode())
                .weight(request.getWeight())
                .weightUnit(request.getWeightUnit())
                .dimensions(request.getDimensions())
                .minStock(request.getMinStock())
                .isActive(true)
                .category(productCategoryRepo.findByGuuid(UUID.fromString(request.getCategoryGuuid()))
                        .orElseThrow(() -> new BadRequestException("Invalid category", "Invalid category")))
                .build();
    }


    public Inventory buildInventoryWithZeroStock(Product product) {
        return Inventory.builder()
                .product(product)
                .quantityInStock(0)
                .lastRestocked(LocalDateTime.now())
                .build();
    }

    public AllProductDTO buildAllProductToEntity(Product product) {
        return AllProductDTO.builder()
                .productId(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .category(product.getCategory().getCategoryName())
                .guuid(product.getGuuid().toString())
                .productId(product.getId())
                .brand(product.getBrand())
                .unit(product.getUnit())
                .price(product.getPrice())
                .minStock(product.getMinStock())
                .isActive(product.getIsActive())
                .build();
    }

    public ProductDTO buildProductToEntity(Product product) {
        return ProductDTO.builder()
                .guuid(product.getGuuid().toString())
                .productId(product.getId())
                .name(product.getName())
                .name(product.getDescription())
                .category(product.getCategory())
                .brand(product.getBrand())
                .unit(product.getUnit())
                .price(product.getPrice())
                .build();
    }

    public ProductLowStockDTO toDto(Product product, Inventory inventory) {
        return ProductLowStockDTO.builder()
                .guuid(product.getGuuid().toString())
                .productId(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .categoryName(product.getCategory().getCategoryName())
                .brand(product.getBrand())
                .unit(product.getUnit())
                .price(product.getPrice())
                .inventory(inventoryMapper.inventorytoDto(inventory))
                .build();
    }
}
