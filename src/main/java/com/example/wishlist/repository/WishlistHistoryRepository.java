package com.example.wishlist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.wishlist.entity.WishlistHistory;

public interface WishlistHistoryRepository extends JpaRepository<WishlistHistory, Long> {

    List<WishlistHistory> findByUserId(Long userId);

}
