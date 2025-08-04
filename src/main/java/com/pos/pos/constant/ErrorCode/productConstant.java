package com.pos.pos.constant.ErrorCode;

public class productConstant {


    public static final String PRODUCT_CATEGORY_NAME_REQUIRED_C = "PC-ERR-01";
    public static final String PRODUCT_CATEGORY_NAME_REQUIRED_M = "Product category name is required.";

    public static final String PRODUCT_CATEGORY_NAME_TOO_SHORT_C = "PC-ERR-02";
    public static final String PRODUCT_CATEGORY_NAME_TOO_SHORT_M = "Product category name is too short.";

    public static final String PRODUCT_CATEGORY_NAME_EXCEEDS_LIMIT_C = "PC-ERR-03";
    public static final String PRODUCT_CATEGORY_NAME_EXCEEDS_LIMIT_M = "Category name should not exceed 50 characters.";

    public static final String PRODUCT_CATEGORY_ALREADY_EXISTS_C = "PC-ERR-04";
    public static final String PRODUCT_CATEGORY_ALREADY_EXISTS_M = "Category name already exists.";

    public static final String PRODUCT_CATEGORY_NOT_FOUND_C = "PC-ERR-05";
    public static final String PRODUCT_CATEGORY_NOT_FOUND_M = "Product category not found.";

    public static final String PRODUCT_CATEGORY_CREATED_SUCCESS_C = "PC-SUC-01";
    public static final String PRODUCT_CATEGORY_CREATED_SUCCESS_M = "Product category created successfully.";

    public static final String PRODUCT_CATEGORY_UPDATED_SUCCESS_C = "PC-SUC-02";
    public static final String PRODUCT_CATEGORY_UPDATED_SUCCESS_M = "Product category updated successfully.";

    public static final String PRODUCT_CATEGORY_DELETED_SUCCESS_C = "PC-SUC-03";
    public static final String PRODUCT_CATEGORY_DELETED_SUCCESS_M = "Product category deleted successfully.";

    public static final String EMAIL_INVALID_C = "EMP-ERR-003";
    public static final String EMAIL_INVALID_M = "Invalid email format.";

    public static final String EMAIL_REQUIRED_M = "Email is required.";
    public static final String EMAIL_REQUIRED_C = "EMP-ERR-22";
    public static final String EMAIL_ALREADY_EXISTS_M = "Email already exists.";
    public static final String EMAIL_ALREADY_EXISTS_C = "EMP-ERR-25";
    public static final String SUPPLIER_NAME_REQUIRED_C = "EMP_ERR_26";
    public static final String SUPPLIER_NAME_REQUIRED_M = "Supplier name is required";

    public static final String PHONE_REQUIRED_C = "EMP-ERR-27";
    public static final String PHONE_REQUIRED_M = "Phone number is required";

}
