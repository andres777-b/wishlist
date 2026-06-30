package com.example.wishlist.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.wishlist.dto.WishlistHistoryResponseDTO;
import com.example.wishlist.service.WishlistHistoryService;

import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequiredArgsConstructor
@RequestMapping("/wishlist-history")
public class WishlistHistoryController {

    private final WishlistHistoryService wishlistHistoryService;

    @GetMapping("/{userId}")
    public ResponseEntity<List<WishlistHistoryResponseDTO>> getHistoryByUser(@PathVariable Long userId) {

        return ResponseEntity.ok(wishlistHistoryService.getHistoryByUser(userId));
    }

}
