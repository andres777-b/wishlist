package com.example.wishlist.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.wishlist.dto.ProductRequestDTO;
import com.example.wishlist.dto.ProductResponseDTO;
import com.example.wishlist.entity.Product;
import com.example.wishlist.exceptions.ResourceNotFoundException;
import com.example.wishlist.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public ProductResponseDTO create(ProductRequestDTO request) {

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .dateCreated(LocalDate.now())
                .build();

        repository.save(product);
        
        return mapToResponse(product);
    }

    @Override
    public List<ProductResponseDTO> findAll() {

        return repository.findAll()
        .stream()
        .map(this::mapToResponse)
        .toList();
    }

    @Override
    public ProductResponseDTO update(Long id, ProductRequestDTO request) {

        Product product = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setDateUpdated(LocalDate.now());

        repository.save(product);

        return mapToResponse(product);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    private ProductResponseDTO mapToResponse(Product product) {

        return ProductResponseDTO.builder()
        .id(product.getId())
        .name(product.getName())
        .description(product.getDescription())
        .price(product.getPrice())
        .stock(product.getStock())
        .build();
    }

}
