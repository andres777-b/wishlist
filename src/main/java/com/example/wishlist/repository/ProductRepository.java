package com.example.wishlist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.wishlist.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
