package com.example.wishlist.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.wishlist.dto.WishlistHistoryResponseDTO;
import com.example.wishlist.dto.WishlistResponseDTO;
import com.example.wishlist.entity.Wishlist;
import com.example.wishlist.entity.WishlistHistory;
import com.example.wishlist.repository.ProductRepository;
import com.example.wishlist.repository.UserRepository;
import com.example.wishlist.repository.WishlistHistoryRepository;
import com.example.wishlist.repository.WishlistRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WishlistHistoryServiceImpl
        implements WishlistHistoryService {

    private final WishlistHistoryRepository
            wishlistHistoryRepository;

    @Override
    public List<WishlistHistoryResponseDTO> getHistoryByUser(
            Long userId) {

        return wishlistHistoryRepository
                .findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private WishlistHistoryResponseDTO mapToResponse(
            WishlistHistory history) {

        return WishlistHistoryResponseDTO.builder()
                .id(history.getId())
                .username(
                        history.getUser().getUsername())
                .productName(
                        history.getProduct().getName())
                .action(history.getAction())
                .quantity(history.getQuantity())
                .createdAt(history.getCreatedAt())
                .build();
    }

}

