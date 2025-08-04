package com.pos.pos.validation;

import com.pos.pos.payload.request.NewSupplierRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SupplierValidation {
    private final EmailValidator emailValidator;
    public void validateSupplier(NewSupplierRequest request){
        emailValidator.validate(request.getEmail());

    }
//    public void

}
