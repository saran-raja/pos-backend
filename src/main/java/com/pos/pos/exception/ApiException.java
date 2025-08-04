package com.pos.pos.exception;

import lombok.Getter;


@Getter
public abstract class ApiException extends RuntimeException {

    private final String errorCode;

    /**
     * Constructs an ApiException with the specified detail message and error code.
     *
     * @param message   the detail message
     * @param errorCode the error code related to the exception
     */
    public ApiException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
}
