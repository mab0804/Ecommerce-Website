package com.example.ecommerce_backend.service;

import com.example.ecommerce_backend.dto.DashboardResponse;
import com.example.ecommerce_backend.model.Order;
import com.example.ecommerce_backend.repository.OrderRepository;
import com.example.ecommerce_backend.repository.ReviewRepository;
import com.example.ecommerce_backend.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final OrderRepository orderRepository;
    private final WishlistRepository wishlistRepository;
    private final ReviewRepository reviewRepository;

    private String getCurrentUsername() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
    }

    public DashboardResponse getDashboard() {

        String username = getCurrentUsername();

        List<Order> orders =
                orderRepository.findByUsername(username);

        int totalSpent = 0;

        for (Order order : orders) {
            totalSpent += order.getTotalCostCents();
        }

        return new DashboardResponse(

                orders.size(),

                wishlistRepository
                        .findByUsername(username)
                        .size(),

                reviewRepository
                        .findByUsername(username)
                        .size(),

                totalSpent
        );
    }
}