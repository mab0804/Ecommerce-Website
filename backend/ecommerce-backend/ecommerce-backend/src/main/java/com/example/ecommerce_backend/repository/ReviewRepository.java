package com.example.ecommerce_backend.repository;

import com.example.ecommerce_backend.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository
        extends JpaRepository<Review, Long> {

    List<Review> findByProductId(
            String productId
    );

    Optional<Review> findByUsernameAndProductId(
            String username,
            String productId
    );

    List<Review> findByUsername(String username);
}