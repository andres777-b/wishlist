package com.example.wishlist.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.wishlist.dto.WishlistRequestDTO;
import com.example.wishlist.dto.WishlistResponseDTO;
import com.example.wishlist.entity.Product;
import com.example.wishlist.entity.User;
import com.example.wishlist.entity.Wishlist;
import com.example.wishlist.entity.WishlistHistory;
import com.example.wishlist.exceptions.ResourceNotFoundException;
import com.example.wishlist.repository.ProductRepository;
import com.example.wishlist.repository.UserRepository;
import com.example.wishlist.repository.WishlistHistoryRepository;
import com.example.wishlist.repository.WishlistRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl implements WishlistService {
        private final WishlistHistoryRepository wishlistHistoryRepository;
        private final WishlistRepository repository;
        private final UserRepository userRepository;
        private final ProductRepository productRepository;

        
        @Override
        public WishlistResponseDTO addProduct(WishlistRequestDTO request) {

        User user = userRepository.findById(request.getUserId()).orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        Product product = productRepository.findById(request.getProductId()).orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

        Wishlist wishlist = Wishlist.builder()
                .user(user)
                .product(product)
                .quantity(request.getQuantity())
                .createdAt(LocalDateTime.now())
                .build();

        repository.save(wishlist);

        WishlistHistory history = WishlistHistory.builder()
                .user(user)
                .product(product)
                .action("ADD")
                .quantity(request.getQuantity())
                .createdAt(LocalDate.now())
                .build();
                
                wishlistHistoryRepository.save(history);

        return WishlistResponseDTO.builder()
                .id(wishlist.getId())
                .productName(product.getName())
                .quantity(wishlist.getQuantity())
                .outOfStock(product.getStock() <= 0)
                .build();
        }

        

        @Override
        public List<WishlistResponseDTO> getWishlist(Long userId) {

        return repository.findByUserId(userId).stream()
        .map(wishlist -> WishlistResponseDTO.builder()
        .id(wishlist.getId())
        .productName(wishlist.getProduct().getName())
        .quantity(wishlist.getQuantity())
        .outOfStock(wishlist.getProduct().getStock() <= 0)
        .build()).toList();
        }

        @Override
        public void delete(Long id) {

        Wishlist wishlist = repository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Lista de deseos no encontrada"));

        // guardar historial (si esto funciona no lo vuelvo a tocar)
        WishlistHistory history = WishlistHistory.builder()
        .user(wishlist.getUser())
        .product(wishlist.getProduct())
        .action("DELETE")
        .quantity(wishlist.getQuantity())
        .createdAt(LocalDate.now())
        .build();
        
        wishlistHistoryRepository.save(history);

        repository.delete(wishlist); 
        }
}
