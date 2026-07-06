package com.example.ecommerce_backend.service;

import com.example.ecommerce_backend.model.CartItem;
import com.example.ecommerce_backend.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartItemService {

    private final CartItemRepository cartItemRepository;

    private String getCurrentUsername() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
    }

    public List<CartItem> getCartItems() {
        return cartItemRepository.findByUsername(
                getCurrentUsername()
        );
    }

    public CartItem saveCartItem(CartItem cartItem) {
        cartItem.setUsername(getCurrentUsername());

        return cartItemRepository.save(cartItem);
    }

    public void deleteCartItem(String productId) {

        CartItem cartItem = cartItemRepository
                .findById(productId)
                .orElseThrow();

        if (!cartItem.getUsername().equals(getCurrentUsername())) {
            throw new RuntimeException("Unauthorized access");
        }

        cartItemRepository.delete(cartItem);
    }

    public CartItem updateCartItem(
            String productId,
            Integer quantity
    ) {

        CartItem cartItem = cartItemRepository
                .findById(productId)
                .orElseThrow();

        if (!cartItem.getUsername().equals(getCurrentUsername())) {
            throw new RuntimeException("Unauthorized access");
        }

        cartItem.setQuantity(quantity);

        return cartItemRepository.save(cartItem);
    }

    public CartItem getCartItemByProductId(
            String productId
    ) {

        CartItem cartItem = cartItemRepository
                .findById(productId)
                .orElseThrow();

        if (!cartItem.getUsername().equals(getCurrentUsername())) {
            throw new RuntimeException("Unauthorized access");
        }

        return cartItem;
    }
}