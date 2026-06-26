package com.co.tech.prot.application.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public class CustomException extends RuntimeException {
    private final String fullError;
    private HttpStatusCode httpStatusCode = HttpStatus.INTERNAL_SERVER_ERROR;

    public CustomException(String message, String fullError) {
        super(message);
        this.fullError = fullError;
    }

    public CustomException(String message, String fullError, HttpStatusCode httpStatusCode) {
        super(message);
        this.fullError = fullError;
        this.httpStatusCode = httpStatusCode;
    }
}
