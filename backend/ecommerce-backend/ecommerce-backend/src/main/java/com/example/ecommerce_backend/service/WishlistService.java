package com.example.ecommerce_backend.service;

import com.example.ecommerce_backend.model.WishlistItem;
import com.example.ecommerce_backend.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WishlistService {

    private final WishlistRepository wishlistRepository;

    private String getCurrentUsername() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
    }

    public List<WishlistItem> getWishlistItems() {
        return wishlistRepository.findByUsername(
                getCurrentUsername()
        );
    }

    public WishlistItem addToWishlist(
            String productId
    ) {

        String username = getCurrentUsername();

        if (wishlistRepository
                .findByUsernameAndProductId(
                        username,
                        productId
                )
                .isPresent()) {

            throw new RuntimeException(
                    "Product already in wishlist"
            );
        }

        WishlistItem item =
                new WishlistItem();

        item.setUsername(username);
        item.setProductId(productId);

        return wishlistRepository.save(item);
    }

    public void removeFromWishlist(
            String productId
    ) {

        wishlistRepository
                .deleteByUsernameAndProductId(
                        getCurrentUsername(),
                        productId
                );
    }

    public boolean isWishlisted(
            String productId
    ) {

        return wishlistRepository
                .findByUsernameAndProductId(
                        getCurrentUsername(),
                        productId
                )
                .isPresent();
    }
}