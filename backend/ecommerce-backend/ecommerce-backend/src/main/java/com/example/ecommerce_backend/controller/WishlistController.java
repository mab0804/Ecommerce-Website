package com.example.ecommerce_backend.controller;

import com.example.ecommerce_backend.model.Product;
import com.example.ecommerce_backend.model.WishlistItem;
import com.example.ecommerce_backend.repository.ProductRepository;
import com.example.ecommerce_backend.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class WishlistController {

    private final WishlistService wishlistService;
    private final ProductRepository productRepository;

    @GetMapping
    public List<?> getWishlist(
            @RequestParam(required = false) String expand
    ) {

        List<WishlistItem> wishlistItems =
                wishlistService.getWishlistItems();

        if (!"product".equals(expand)) {
            return wishlistItems;
        }

        List<Map<String, Object>> response =
                new ArrayList<>();

        for (WishlistItem item : wishlistItems) {

            Product product =
                    productRepository
                            .findById(item.getProductId())
                            .orElse(null);

            Map<String, Object> map =
                    new HashMap<>();

            map.put("id", item.getId());
            map.put("productId", item.getProductId());
            map.put("product", product);

            response.add(map);
        }

        return response;
    }

    @PostMapping("/{productId}")
    public WishlistItem addToWishlist(
            @PathVariable String productId
    ) {
        return wishlistService
                .addToWishlist(productId);
    }

    @DeleteMapping("/{productId}")
    public void removeFromWishlist(
            @PathVariable String productId
    ) {
        wishlistService
                .removeFromWishlist(productId);
    }

    @GetMapping("/check/{productId}")
    public boolean isWishlisted(
            @PathVariable String productId
    ) {
        return wishlistService
                .isWishlisted(productId);
    }
}