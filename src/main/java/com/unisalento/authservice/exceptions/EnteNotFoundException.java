package com.unisalento.authservice.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class EnteNotFoundException extends Exception {
    public EnteNotFoundException() {
        super();
    }

    public EnteNotFoundException(String message) {
        super(message);
    }

    public EnteNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public EnteNotFoundException(Throwable cause) {
        super(cause);
    }

    protected EnteNotFoundException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
