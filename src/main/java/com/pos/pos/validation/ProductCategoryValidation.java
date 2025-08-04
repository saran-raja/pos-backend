package com.pos.pos.validation;

import com.pos.pos.constant.ErrorCode.productConstant;
import com.pos.pos.exception.BadRequestException;
import com.pos.pos.payload.request.ProductCategoryRequest;
import com.pos.pos.repository.ProductCategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductCategoryValidation {
    private final ProductCategoryRepo productCategoryRepo;

    public void validateCreateCategory(ProductCategoryRequest request) {
        if (request.getCategoryName() == null || request.getCategoryName().trim().isEmpty()) {
            throw new BadRequestException(productConstant.PRODUCT_CATEGORY_NAME_REQUIRED_C, productConstant.PRODUCT_CATEGORY_NAME_REQUIRED_M);
        }

//    if(productCategoryRepo.existsByCategoryName(request.getCategoryName())){
//   throw new BadRequestException(productConstant.PRODUCT_CATEGORY_ALREADY_EXISTS_C,productConstant.PRODUCT_CATEGORY_ALREADY_EXISTS_M);
//    }
        if (request.getCategoryName().length() > 50) {
            throw new BadRequestException(productConstant.PRODUCT_CATEGORY_NAME_EXCEEDS_LIMIT_C, productConstant.PRODUCT_CATEGORY_NAME_EXCEEDS_LIMIT_M);
        }
    }
}

