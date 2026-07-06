package com.example.ecommerce_backend.controller;

import com.example.ecommerce_backend.model.CartItem;
import com.example.ecommerce_backend.model.Product;
import com.example.ecommerce_backend.repository.ProductRepository;
import com.example.ecommerce_backend.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/cart-items")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CartController {

    private final CartItemService cartItemService;
    private final ProductRepository productRepository;

    @GetMapping
    public List<?> getCartItems(
            @RequestParam(required = false) String expand
    ) {

        List<CartItem> cartItems = cartItemService.getCartItems();

        if (!"product".equals(expand)) {
            return cartItems;
        }

        List<Map<String, Object>> response = new ArrayList<>();

        for (CartItem cartItem : cartItems) {

            Product product = productRepository
                    .findById(cartItem.getProductId())
                    .orElse(null);

            Map<String, Object> item = new HashMap<>();

            item.put("productId", cartItem.getProductId());
            item.put("quantity", cartItem.getQuantity());
            item.put("deliveryOptionId", cartItem.getDeliveryOptionId());
            item.put("product", product);

            response.add(item);
        }

        return response;
    }

    @PostMapping
    public CartItem addToCart(
            @RequestBody CartItem cartItem
    ) {

        if (cartItem.getProductId() == null ||
                cartItem.getDeliveryOptionId() == null ||
                cartItem.getQuantity() == null) {

            throw new RuntimeException("Invalid cart item data");
        }

        return cartItemService.saveCartItem(cartItem);
    }

    @PutMapping("/{productId}")
    public CartItem updateCartItem(
            @PathVariable String productId,
            @RequestBody Map<String, Object> request
    ) {

        CartItem cartItem = cartItemService
                .getCartItemByProductId(productId);

        if (request.containsKey("quantity")) {
            cartItem.setQuantity(
                    ((Number) request.get("quantity")).intValue()
            );
        }

        if (request.containsKey("deliveryOptionId")) {
            cartItem.setDeliveryOptionId(
                    request.get("deliveryOptionId").toString()
            );
        }

        return cartItemService.saveCartItem(cartItem);
    }

    @DeleteMapping("/{productId}")
    public void deleteCartItem(
            @PathVariable String productId
    ) {
        cartItemService.deleteCartItem(productId);
    }
}