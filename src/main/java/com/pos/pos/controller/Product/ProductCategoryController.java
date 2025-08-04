package com.pos.pos.controller.Product;


import com.pos.pos.dto.ProductCatogegoryDTO;
import com.pos.pos.payload.request.ProductCategoryRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Product Category")

@RequestMapping("api/product")
public class ProductCategoryController {
    private final ProductService productService;

    @Operation(summary = "Create new product category")
    @PostMapping("{tenantId}/new-product-category")
    public ResponseEntity<CustomResponse<ProductCatogegoryDTO>> createCategory(@PathVariable("tenantId") String tenantId, @RequestBody ProductCategoryRequest productCategoryRequest) {
        CustomResponse<ProductCatogegoryDTO> response = productService.createProductCategory(tenantId, productCategoryRequest);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @Operation(summary = "Get all product category for company")
    @GetMapping("{tenantId}/get-product-by-company")
    public ResponseEntity<CustomResponse<List<ProductCatogegoryDTO>>> getProductCategory(@PathVariable("tenantId") String tenantId) {
        CustomResponse<List<ProductCatogegoryDTO>> response = productService.getProductCategoriesByCompany(tenantId);
        productService.getProductCategoriesByCompany(tenantId);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

}
