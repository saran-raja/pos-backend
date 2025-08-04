package com.pos.pos.exception;

/**
 * Exception thrown when a request is deemed invalid (bad request).
 */
public class BadRequestException extends ApiException {

    /**
     * Constructs a BadRequestException with the specified detail message and error code.
     *
     * @param message   the detail message
     * @param errorCode the error code related to this exception
     */
    public BadRequestException(String errorCode, String message) {
        super(errorCode, message);
    }
}