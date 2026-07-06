package com.example.ecommerce_backend.controller;

import com.example.ecommerce_backend.model.Order;
import com.example.ecommerce_backend.model.OrderProduct;
import com.example.ecommerce_backend.model.Product;
import com.example.ecommerce_backend.repository.ProductRepository;
import com.example.ecommerce_backend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    private final ProductRepository productRepository;
    @GetMapping
    public List<?> getOrders(
            @RequestParam(required = false) String expand
    ) {

        List<Order> orders = orderService.getOrders();

        if (!"product".equals(expand)) {
            return orders;
        }

        List<Map<String, Object>> response = new ArrayList<>();

        for (Order order : orders) {

            Map<String, Object> orderMap = new HashMap<>();

            orderMap.put("id", order.getId());
            orderMap.put("orderTimeMs", order.getOrderTimeMs());
            orderMap.put("totalCostCents", order.getTotalCostCents());

            List<Map<String, Object>> products = new ArrayList<>();

            for (OrderProduct orderProduct : order.getProducts()) {

                Product product = productRepository
                        .findById(orderProduct.getProductId())
                        .orElse(null);

                Map<String, Object> productMap = new HashMap<>();

                productMap.put("product", product);
                productMap.put("quantity", orderProduct.getQuantity());
                productMap.put(
                        "estimatedDeliveryTimeMs",
                        orderProduct.getEstimatedDeliveryTimeMs()
                );

                products.add(productMap);
            }

            orderMap.put("products", products);

            response.add(orderMap);
        }

        return response;
    }

    @PostMapping
    public Order createOrder() {
        return orderService.createOrder();
    }
}