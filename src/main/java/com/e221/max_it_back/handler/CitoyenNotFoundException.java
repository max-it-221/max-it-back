package com.e221.max_it_back.handler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CitoyenNotFoundException extends RuntimeException {
    public CitoyenNotFoundException(String message) { super(message); }
}