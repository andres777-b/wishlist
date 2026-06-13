package com.example.wishlist.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.wishlist.dto.WishlistRequestDTO;
import com.example.wishlist.dto.WishlistResponseDTO;

public interface WishlistService {

    WishlistResponseDTO addProduct(WishlistRequestDTO request);

    List<WishlistResponseDTO> getWishlist(Long userId);

    void delete(Long id);

}
