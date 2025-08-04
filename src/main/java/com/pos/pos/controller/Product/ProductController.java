package com.pos.pos.controller.Product;

import com.pos.pos.dto.AllProductDTO;
import com.pos.pos.dto.ProductDTO;
import com.pos.pos.dto.ProductImportDTO;
import com.pos.pos.dto.ProductLowStockDTO;
import com.pos.pos.payload.request.NewProductRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.service.ProductImportService;
import com.pos.pos.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@Tag(name = "Product")
@RequestMapping("api/product")
public class ProductController {
    private final ProductService productService;
    private final ProductImportService importService;


    @Operation(summary = "Create new product")

    @PostMapping("{tenantId}/add-product")
    public ResponseEntity<CustomResponse<Void>> addNewProduct(@PathVariable("tenantId") String tenantId, @RequestBody NewProductRequest newProductRequest) {
        CustomResponse<Void> response = productService.createProduct(tenantId, newProductRequest);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @Operation(summary = "get all products by company")
    @GetMapping("all-products/{tenantId}")
    public ResponseEntity<CustomResponse<List<AllProductDTO>>> allproductsByCompany(@PathVariable("tenantId") String tenantId) {
        CustomResponse<List<AllProductDTO>> response = productService.getAllProducts(tenantId);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @Operation(summary = "get product")
    @GetMapping("get-product")
    public ResponseEntity<CustomResponse<ProductDTO>> productbyid(UUID productGuuid) {
        CustomResponse<ProductDTO> response = productService.getProduct(productGuuid);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @Operation(summary = "Get Low Stock Products by Company")
    @GetMapping("{tenantId}/get-low-stock")
    public ResponseEntity<CustomResponse<List<ProductLowStockDTO>>> getLowStock(@PathVariable("tenantId") String tenantId) {
        CustomResponse<List<ProductLowStockDTO>> response = productService.getLowStockProducts(tenantId);

        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
//    public ResponseEntity<CustomResponse<List<ProductDTO>>>
//    @Operation(summary = "Get all products by Company")
//    @PostMapping("tenantID/get-low-products")
//    public ResponseEntity<CustomResponse<List<ProductLowStockDTO>>> getLowStock(){
//        return null
//    }

    @Operation(summary = "Import products from Excel file",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @io.swagger.v3.oas.annotations.media.Content(
                            mediaType = "multipart/form-data"
                    )
            )
    )
    @PostMapping(value = "{tenantId}/import", consumes = "multipart/form-data")
    public ResponseEntity<CustomResponse<List<ProductDTO>>> importProducts(
            @PathVariable String tenantId,
            @RequestParam("file") MultipartFile file) {
        try {
            List<ProductImportDTO> imported = importService.parseExcelFile(file);
            List<ProductDTO> saved = productService.bulkCreate(tenantId, imported);
            CustomResponse<List<ProductDTO>> response = CustomResponse.success("Products imported", saved);
            return ResponseEntity.status(response.getStatusCode()).body(response);
        } catch (IOException e) {
            CustomResponse<List<ProductDTO>> errorResponse = CustomResponse.error("IMPORT_IO_ERROR", "Failed to read Excel file: " + e.getMessage());
            return ResponseEntity.status(errorResponse.getStatusCode()).body(errorResponse);
        }
    }


    @Operation(summary = "make product Inactive by tenant and product UUID")
    @PostMapping("{tenantId}/inactive-product/{productId}")
    public ResponseEntity<CustomResponse<Void>> deleteProduct(
            @PathVariable("tenantId") String tenantId,
            @PathVariable("productId") UUID productId) {
        CustomResponse<Void> response = productService.makeProductInactive(tenantId, productId);
        return ResponseEntity.status(response.getStatusCode()).body(response);

    }

    @Operation(summary = "Permanently delete product (only if inactive)")
    @DeleteMapping("{tenantId}/delete-product/{productId}")
    public ResponseEntity<CustomResponse<Void>> permanentlyDeleteProduct(
            @PathVariable("tenantId") String tenantId,
            @PathVariable("productId") UUID productId) {

        CustomResponse<Void> response = productService.deleteProductIfInactive(tenantId, productId);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

}




