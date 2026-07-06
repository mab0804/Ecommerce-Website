package com.example.ecommerce_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {

    private Integer totalOrders;

    private Integer wishlistItems;

    private Integer reviews;

    private Integer totalSpent;
}