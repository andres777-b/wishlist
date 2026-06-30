package com.example.wishlist.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.wishlist.dto.HttpGlobalResponseDTO;
import com.example.wishlist.dto.MessageResponseDTO;
import com.example.wishlist.dto.ProductRequestDTO;
import com.example.wishlist.dto.ProductResponseDTO;
import com.example.wishlist.service.ProductService;

import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    /**
     * Crear producto
     */
    @PostMapping
    public ResponseEntity<HttpGlobalResponseDTO<ProductResponseDTO>> create(@RequestBody ProductRequestDTO request) {
        ProductResponseDTO response = service.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(HttpGlobalResponseDTO.<ProductResponseDTO>builder().success(true)
        .message("Producto creado correctamente")
        .data(response)
        .build());
    }

    /**
     * Listar productos
     */
    @GetMapping
    public ResponseEntity<HttpGlobalResponseDTO<List<ProductResponseDTO>>> findAll() {
        List<ProductResponseDTO> response = service.findAll();

        return ResponseEntity.ok(HttpGlobalResponseDTO.<List<ProductResponseDTO>>builder().success(true)
        .message("Productos obtenidos correctamente")
        .data(response)
        .build());
    }

    /**
     * Actualizar producto
     */
    @PutMapping("/{id}")
    public ResponseEntity<HttpGlobalResponseDTO<ProductResponseDTO>> update(@PathVariable Long id, @RequestBody ProductRequestDTO request) {
        ProductResponseDTO response = service.update(id, request);

        return ResponseEntity.ok(HttpGlobalResponseDTO.<ProductResponseDTO>builder()
        .success(true)
        .message("Producto actualizado correctamente")
        .data(response)
        .build());
    }

    /**
     * Eliminar producto
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<MessageResponseDTO> delete(@PathVariable Long id) {
        service.delete(id);

        return ResponseEntity.ok(MessageResponseDTO.builder().message("Producto eliminado correctamente").build());
    }

}
