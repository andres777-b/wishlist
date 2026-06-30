package com.example.wishlist.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.wishlist.dto.WishlistRequestDTO;
import com.example.wishlist.dto.WishlistResponseDTO;
import com.example.wishlist.service.WishlistService;

import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService service;

    @PostMapping
    public WishlistResponseDTO addProduct(@RequestBody WishlistRequestDTO request) {

        return service.addProduct(request);
    }

    @GetMapping("/{userId}")
    public List<WishlistResponseDTO> getWishlist(@PathVariable Long userId) {

        return service.getWishlist(userId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        service.delete(id);
    }

}
