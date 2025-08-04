package com.pos.pos.payload.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

import java.net.http.HttpHeaders;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomResponse<T> {
    private boolean success;
    private int statusCode;
    private String message;
    private String errorCode;
    private HttpHeaders headers;
    private T body;

 public static <T>CustomResponse<T>success(String message){
return  CustomResponse.<T>builder()
        .success(true)
        .statusCode(HttpStatus.OK.value())
        .message(message)
        .build();

    }
    public static <T> CustomResponse<T> success(String message, T body) {
        return CustomResponse.<T>builder()
                .success(true)
                .statusCode(HttpStatus.OK.value())
                .message(message)
                .body(body)
                .build();
    }

    public static <T> CustomResponse<T> error(String errorCode, String message) {
        return CustomResponse.<T>builder()
                .success(false)
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .errorCode(errorCode)
                .message(message)
                .build();
    }

    public static <T> CustomResponse<T> of(HttpStatus status, String message, T body) {
        return CustomResponse.<T>builder()
                .success(status.is2xxSuccessful())
                .statusCode(status.value())
                .message(message)
                .body(body)
                .build();
    }}

