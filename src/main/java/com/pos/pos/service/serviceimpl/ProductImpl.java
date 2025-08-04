package com.pos.pos.service.serviceimpl;

import com.pos.pos.constant.ErrorCode.productConstant;
import com.pos.pos.domain.Company;
import com.pos.pos.domain.Inventory;
import com.pos.pos.domain.Product;
import com.pos.pos.domain.ProductCategory;
import com.pos.pos.dto.*;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.mapper.ProductMapper;
import com.pos.pos.payload.request.NewProductRequest;
import com.pos.pos.payload.request.ProductCategoryRequest;
import com.pos.pos.payload.response.CustomResponse;
import com.pos.pos.repository.CompanyRepo;
import com.pos.pos.repository.InventoryRepo;
import com.pos.pos.repository.ProductCategoryRepo;
import com.pos.pos.repository.ProductRepo;
import com.pos.pos.service.ProductService;
import com.pos.pos.validation.ProductCategoryValidation;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ProductImpl implements ProductService {
    private final ProductMapper productMapper;
    private final ProductCategoryRepo productCategoryRepo;
    private final ProductRepo productRepo;
    private final ProductCategoryValidation productCategoryValidation;
    private final InventoryRepo inventoryRepo;
    private final CompanyRepo companyRepo;

    @Override
    public CustomResponse<ProductCatogegoryDTO> createProductCategory(String tenantId, ProductCategoryRequest productCategoryRequest) {
        UUID guuid = UUID.fromString(tenantId);

        Company company = companyRepo.findByGuuid(guuid)
                .orElseThrow(() -> new BadRequestException("", "Invalid tenant ID"));
        boolean exists = productCategoryRepo.existsByCategoryNameAndCompany(productCategoryRequest.getCategoryName(), company);
        if (exists) {
            throw new BadRequestException(productConstant.PRODUCT_CATEGORY_ALREADY_EXISTS_C, productConstant.PRODUCT_CATEGORY_ALREADY_EXISTS_M);
        }
        productCategoryValidation.validateCreateCategory(productCategoryRequest);
        ProductCategory productCategory = productMapper.buildRequestToEntity(productCategoryRequest);
        productCategory.setCompany(company);
        productCategoryRepo.save(productCategory);
        ProductCatogegoryDTO product = productMapper.buildEntityToDTO(productCategory);

        return CustomResponse.success("Product Category created Successfully", product);
    }

    @Override
    public CustomResponse<Void> createProduct(String tenantId, NewProductRequest newProductRequest) {
        UUID guuid = UUID.fromString(tenantId);

        Company company = companyRepo.findByGuuid(guuid)
                .orElseThrow(() -> new BadRequestException("", "Invalid tenant ID"));
        boolean exists = productRepo.existsByNameAndCompany(newProductRequest.getName(), company);
        if (exists) {
            throw new BadRequestException("Product already Exists", "Product already Exists");
        }
//        System.out.println("Received product request: " + newProductRequest);

        Product product = productMapper.buildRequestToEntity(newProductRequest);
        product.setCompany(company);
        Product savedProduct = productRepo.save(product);
        Inventory inventory = productMapper.buildInventoryWithZeroStock(savedProduct);
        inventory.setCompany(company);

        inventoryRepo.save(inventory);
        return CustomResponse.success("Product Created Successfully");
    }


    @Override
    public CustomResponse<List<AllProductDTO>> getAllProducts(String tenantId) {
        UUID uuid = UUID.fromString(tenantId);
        List<Product> allProducts = productRepo.findByCompany_Guuid(uuid);
//       AllProductDTO products =productMapper.buildAllProductToEntity(allProductRequest);
        List<AllProductDTO> products = allProducts.stream()
                .map(productMapper::buildAllProductToEntity)
                .collect(Collectors.toList());

        return CustomResponse.success("all products fetched successfully", products);
    }

    @Override
    public CustomResponse<ProductDTO> getProduct(UUID productGuuid) {
        Product product = productRepo.findByGuuid(productGuuid);
        ProductDTO dto = productMapper.buildProductToEntity(product);
        return CustomResponse.success("product fetched successfully", dto);
    }


    @Override
    public CustomResponse<List<ProductCatogegoryDTO>> getProductCategoriesByCompany(String tenantId) {
        UUID guuid = UUID.fromString(tenantId);
        System.out.println("guuid ==>" + guuid);

        Company company = companyRepo.findByGuuid(guuid)
                .orElseThrow(() -> new BadRequestException("", "Invalid tenant ID"));
        List<ProductCategory> categories = productCategoryRepo.findByCompany(company);
        List<ProductCatogegoryDTO> dtoList = categories.stream()
                .map(productMapper::buildEntityToDTO)
                .collect(Collectors.toList());

        return CustomResponse.success("product fetched successfully", dtoList);
    }

    @Override
    public CustomResponse<List<ProductLowStockDTO>> getLowStockProducts(String tenantId) {
        UUID guuid = UUID.fromString(tenantId);

        List<Product> allProducts = productRepo.findByCompany_GuuidAndIsActive(guuid, true);

        List<ProductLowStockDTO> lowStockProducts = allProducts.stream()
                .map(product -> {
                    Optional<Inventory> inventoryOpt = inventoryRepo.findByProduct(product);
                    if (inventoryOpt.isPresent() && product.getMinStock() != null
                            && inventoryOpt.get().getQuantityInStock() < product.getMinStock()) {
                        return productMapper.toDto(product, inventoryOpt.get());
                    }
                    return null;
                })
                .filter(dto -> dto != null)
                .toList();

        return CustomResponse.success("Low stock products fetched", lowStockProducts);
    }


    @Override
    public List<ProductDTO> bulkCreate(String tenantId, List<ProductImportDTO> productList) {
        UUID companyUUID = UUID.fromString(tenantId);
        Company company = companyRepo.findByGuuid(companyUUID)
                .orElseThrow(() -> new BadRequestException("", "Invalid company ID"));

        List<Product> products = productList.stream()
                .map(dto -> {
                    ProductCategory category = productCategoryRepo.findByCategoryName(dto.category())
                            .orElseThrow(() -> new BadRequestException("", "Invalid category name: " + dto.category()));

                    Product product = Product.builder()
                            .name(dto.name())
                            .description(dto.description())
                            .brand(dto.brand())
                            .category(category)
                            .price(dto.price().floatValue())
                            .unit(dto.unit())
                            .company(company)
                            .build();

                    product.setGuuid(UUID.randomUUID());
                    return product;
                })
                .toList();

        List<Product> saved = productRepo.saveAll(products);

        return saved.stream().map(productMapper::buildProductToEntity).toList();
    }

    @Override
    @Transactional
    public CustomResponse<Void> makeProductInactive(String tenantId, UUID productId) {
        UUID companyUUID = UUID.fromString(tenantId);

        Product product = productRepo.findByGuuidAndCompany_Guuid(productId, companyUUID)
                .orElseThrow(() -> new BadRequestException(
                        "PRODUCT_NOT_FOUND",
                        "Product not found for the given tenant and ID"
                ));

        if (Boolean.FALSE.equals(product.getIsActive())) {
            return CustomResponse.success("Product is already inactive", null);
        }

//        boolean isProductInUse = inventoryRepo.existsByProduct(product);
//        if (isProductInUse) {
//            throw new BadRequestException(
//                    "PRODUCT_IN_USE",
//                    "Product is linked to existing inventory and cannot be marked inactive"
//            );
//        }

        product.setIsActive(false);
        productRepo.save(product);

        return CustomResponse.success("Product marked as inactive successfully", null);
    }

    @Override
    @Transactional
    public CustomResponse<Void> deleteProductIfInactive(String tenantId, UUID productId) {
        UUID companyUUID = UUID.fromString(tenantId);

        Product product = productRepo.findByGuuidAndCompany_Guuid(productId, companyUUID)
                .orElseThrow(() -> new BadRequestException(
                        "PRODUCT_NOT_FOUND",
                        "Product not found for the given tenant and ID"
                ));

        if (Boolean.TRUE.equals(product.getIsActive())) {
            throw new BadRequestException(
                    "PRODUCT_ACTIVE",
                    "Product must be marked as inactive before it can be deleted"
            );
        }

//        boolean isProductInUse = inventoryRepo.existsByProduct(product);
//        if (isProductInUse) {
//            throw new BadRequestException(
//                    "PRODUCT_IN_USE",
//                    "Cannot delete: Product is still referenced in inventory"
//            );
//        }
        inventoryRepo.deleteByProduct(product);

        productRepo.delete(product);


        return CustomResponse.success("Inactive product permanently deleted", null);
    }


}
