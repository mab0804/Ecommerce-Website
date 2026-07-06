package com.example.ecommerce_backend.repository;

import com.example.ecommerce_backend.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, String> {
    List<CartItem> findByUsername(String username);
}