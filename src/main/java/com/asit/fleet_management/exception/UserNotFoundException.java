package com.asit.fleet_management.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@Getter
public class UserNotFoundException extends RuntimeException{

    private final HttpStatus httpCode;
    public UserNotFoundException(HttpStatus httpCode, String msg) {
        super(msg);
        this.httpCode = httpCode;
    }
}
