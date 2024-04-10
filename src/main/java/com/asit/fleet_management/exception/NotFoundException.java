package com.asit.fleet_management.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class NotFoundException extends RuntimeException{
    private final HttpStatus httpCode;
    public NotFoundException(HttpStatus httpCode, String msg) {
        super(msg);
        this.httpCode = httpCode;
    }
}
