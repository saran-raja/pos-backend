package com.pos.pos.payload.request;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static com.pos.pos.constant.ErrorCode.productConstant.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NewSupplierRequest {

    @NotBlank(message = PRODUCT_CATEGORY_NAME_REQUIRED_M)
    private String name;

    private String contactName;

    @Column(nullable = false)
    @NotBlank(message = PHONE_REQUIRED_M)
    private String phone;

    @NotBlank(message = EMAIL_REQUIRED_M)
    @Email(message = EMAIL_INVALID_M)
    private String email;

    private String address;

}



