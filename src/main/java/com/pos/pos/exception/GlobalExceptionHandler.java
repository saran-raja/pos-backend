package com.pos.pos.exception;

import com.pos.pos.payload.response.CustomResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

     @ExceptionHandler(BadRequestException.class)

    public ResponseEntity<CustomResponse<Void>> handleBadRequest(BadRequestException ex) {

        CustomResponse<Void> response = CustomResponse.error("BAD_REQUEST", ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

    }

    @ExceptionHandler(Exception.class)

    public ResponseEntity<CustomResponse<Void>> handleGenericException(Exception ex) {

        CustomResponse<Void> response = CustomResponse.error("INTERNAL_SERVER_ERROR",ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);

    }

//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<CustomResponse<Void>> handleValidationException(MethodArgumentNotValidException ex) {
////        StringBuilder errorMessage = new StringBuilder("Validation failed: ");
////        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
////            errorMessage.append(String.format("[%s: %s] ", fieldError.getField(), fieldError.getDefaultMessage()));
////        }
//
//        CustomResponse<Void> response = CustomResponse.error("VALIDATION_ERROR", fieldError.getDefaultMessage()).toString());
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
//    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomResponse<Void>> handleValidationException(MethodArgumentNotValidException ex) {
        FieldError fieldError = ex.getBindingResult().getFieldErrors().get(0);
        String errorMessage = fieldError.getDefaultMessage();

        CustomResponse<Void> response = CustomResponse.error("VALIDATION_ERROR", errorMessage);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

}
