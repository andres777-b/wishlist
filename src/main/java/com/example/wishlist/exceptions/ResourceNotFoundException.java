package com.example.wishlist.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import lombok.Data;

/**
 * Excepción utilizada cuando un recurso no existe.
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructor de la excepción.
     *
     * @param message mensaje del error
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

}
