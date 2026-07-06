package com.example.ecommerce_backend.repository;

import com.example.ecommerce_backend.model.WishlistItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface WishlistRepository
        extends JpaRepository<WishlistItem, Long> {

    List<WishlistItem> findByUsername(
            String username
    );

    Optional<WishlistItem> findByUsernameAndProductId(
            String username,
            String productId
    );

    @Transactional
    @Modifying
    void deleteByUsernameAndProductId(
            String username,
            String productId
    );
}