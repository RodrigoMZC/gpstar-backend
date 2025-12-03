package com.rmr.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;

@Getter
public class AppJsonException extends RuntimeException {
    private final HttpStatus status;

    public AppJsonException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public AppJsonException(String message) {
        super(message);
        this.status = HttpStatus.INTERNAL_SERVER_ERROR;
    }
}
