package com.example.wishlist.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.wishlist.dto.ProductRequestDTO;
import com.example.wishlist.dto.ProductResponseDTO;

@Service
public interface ProductService {

    ProductResponseDTO create(ProductRequestDTO request);

    List<ProductResponseDTO> findAll();

    ProductResponseDTO update(Long id, ProductRequestDTO request);

    void delete(Long id);

}
