package com.pos.pos.service;

import com.pos.pos.dto.*;
import com.pos.pos.payload.request.NewProductRequest;
import com.pos.pos.payload.request.ProductCategoryRequest;
import com.pos.pos.payload.response.CustomResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface ProductService {
    CustomResponse<ProductCatogegoryDTO> createProductCategory(String tenantId, ProductCategoryRequest productCategoryRequest);

    CustomResponse<Void> createProduct(String tenantId, NewProductRequest newProductRequest);

    CustomResponse<List<ProductLowStockDTO>> getLowStockProducts(String tenantId);

    //    CustomResponse<Void> getAllProducts(AllProductRequest allProductRequest);
    CustomResponse<List<AllProductDTO>> getAllProducts(String tenantId);

    CustomResponse<ProductDTO> getProduct(UUID productGuuid);

    CustomResponse<List<ProductCatogegoryDTO>> getProductCategoriesByCompany(String tenantId);

    //    CustomResponse<AllProductDTO> getProduct(UUID productGuuid);
    List<ProductDTO> bulkCreate(String tenantId, List<ProductImportDTO> productList);

    CustomResponse<Void> makeProductInactive(String tenantId, UUID productId);

    CustomResponse<Void> deleteProductIfInactive(String tenantId, UUID productId);


}
