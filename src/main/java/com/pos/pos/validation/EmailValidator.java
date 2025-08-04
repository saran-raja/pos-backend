package com.pos.pos.validation;

import com.pos.pos.constant.ErrorCode.productConstant;
import com.pos.pos.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmailValidator {
     String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
 public void validate(String email){
     if(email ==null||email.trim().isEmpty()){
         throw new BadRequestException(productConstant.EMAIL_REQUIRED_C,productConstant.EMAIL_REQUIRED_M );
     }
     if(!email.matches(EMAIL_PATTERN) ){
         throw  new BadRequestException(productConstant.EMAIL_INVALID_C,productConstant.EMAIL_INVALID_M);
     }

 }
}
