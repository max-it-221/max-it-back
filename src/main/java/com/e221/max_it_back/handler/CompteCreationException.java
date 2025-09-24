package com.e221.max_it_back.handler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class CompteCreationException extends RuntimeException {
    public CompteCreationException(String message, Throwable cause) {
        super(message, cause);
    }
}
