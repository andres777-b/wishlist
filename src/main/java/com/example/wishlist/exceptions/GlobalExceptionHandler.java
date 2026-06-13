package com.example.wishlist.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.wishlist.dto.MessageResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja recursos no encontrados.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<MessageResponseDTO> handleNotFound(ResourceNotFoundException exception) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(MessageResponseDTO.builder().message(exception.getMessage()).build());
    }

    /**
     * Maneja errores generales.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<MessageResponseDTO> handleGeneric(
        Exception exception) {

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(MessageResponseDTO.builder().message(exception.getMessage()).build());
        }

}
