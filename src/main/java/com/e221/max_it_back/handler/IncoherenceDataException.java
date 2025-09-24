package com.e221.max_it_back.handler;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class IncoherenceDataException extends RuntimeException {
    public IncoherenceDataException(String message) { super(message); }
}
