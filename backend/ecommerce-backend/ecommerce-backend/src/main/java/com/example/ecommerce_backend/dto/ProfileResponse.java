package com.example.ecommerce_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfileResponse {

    private String username;

    private String email;

    private String role;

    private Integer totalOrders;

    private Integer wishlistItems;

    private Integer reviews;

    private Integer totalSpent;
}