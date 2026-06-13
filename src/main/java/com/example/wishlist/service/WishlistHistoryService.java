package com.example.wishlist.service;

import java.util.List;

import com.example.wishlist.dto.WishlistHistoryResponseDTO;

public interface WishlistHistoryService {

    List<WishlistHistoryResponseDTO> getHistoryByUser(Long userId);

}
