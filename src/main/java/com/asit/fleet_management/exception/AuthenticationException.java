package com.asit.fleet_management.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class AuthenticationException extends RuntimeException{

    private final HttpStatus httpCode;
    public AuthenticationException(HttpStatus httpCode, String msg) {
        super(msg);
        this.httpCode = httpCode;
    }
}