package com.example.ecommerce_backend.service;

import com.example.ecommerce_backend.model.CartItem;
import com.example.ecommerce_backend.model.DeliveryOption;
import com.example.ecommerce_backend.model.Product;
import com.example.ecommerce_backend.repository.CartItemRepository;
import com.example.ecommerce_backend.repository.DeliveryOptionRepository;
import com.example.ecommerce_backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PaymentSummaryService {

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final DeliveryOptionRepository deliveryOptionRepository;

    private String getCurrentUsername() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
    }

    public Map<String, Object> getPaymentSummary() {

        List<CartItem> cartItems =
                cartItemRepository.findByUsername(
                        getCurrentUsername()
                );

        int totalItems = 0;
        int productCostCents = 0;
        int shippingCostCents = 0;

        for (CartItem cartItem : cartItems) {

            Product product = productRepository
                    .findById(cartItem.getProductId())
                    .orElseThrow();

            DeliveryOption deliveryOption =
                    deliveryOptionRepository
                            .findById(
                                    cartItem.getDeliveryOptionId()
                            )
                            .orElseThrow();

            totalItems += cartItem.getQuantity();

            productCostCents +=
                    product.getPriceCents()
                            * cartItem.getQuantity();

            shippingCostCents +=
                    deliveryOption.getPriceCents();
        }

        int totalCostBeforeTaxCents =
                productCostCents + shippingCostCents;

        int taxCents =
                (int) (totalCostBeforeTaxCents * 0.1);

        int totalCostCents =
                totalCostBeforeTaxCents + taxCents;

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "totalItems",
                totalItems
        );

        response.put(
                "productCostCents",
                productCostCents
        );

        response.put(
                "shippingCostCents",
                shippingCostCents
        );

        response.put(
                "totalCostBeforeTaxCents",
                totalCostBeforeTaxCents
        );

        response.put(
                "taxCents",
                taxCents
        );

        response.put(
                "totalCostCents",
                totalCostCents
        );

        return response;
    }
}