package com.example.ecommerce_backend.config;

import com.example.ecommerce_backend.model.CartItem;
import com.example.ecommerce_backend.model.DeliveryOption;
import com.example.ecommerce_backend.model.Order;
import com.example.ecommerce_backend.model.Product;
import com.example.ecommerce_backend.repository.CartItemRepository;
import com.example.ecommerce_backend.repository.DeliveryOptionRepository;
import com.example.ecommerce_backend.repository.OrderRepository;
import com.example.ecommerce_backend.repository.ProductRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    private final DeliveryOptionRepository deliveryOptionRepository;
    private final OrderRepository orderRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void run(String... args) throws Exception {

        loadProducts();
        loadDeliveryOptions();
        loadCartItems();
        loadOrders();

        System.out.println("Data loaded successfully.");
    }

    private void loadProducts() throws Exception {

        if (productRepository.count() > 0) {
            return;
        }

        List<Product> products = objectMapper.readValue(
                new ClassPathResource("data/products.json").getInputStream(),
                new TypeReference<List<Product>>() {}
        );

        productRepository.saveAll(products);

        System.out.println(products.size() + " products inserted.");
    }

    private void loadDeliveryOptions() throws Exception {

        if (deliveryOptionRepository.count() > 0) {
            return;
        }

        List<DeliveryOption> deliveryOptions = objectMapper.readValue(
                new ClassPathResource("data/delivery-options.json").getInputStream(),
                new TypeReference<List<DeliveryOption>>() {}
        );

        deliveryOptionRepository.saveAll(deliveryOptions);

        System.out.println(deliveryOptions.size() + " delivery options inserted.");
    }

    private void loadCartItems() throws Exception {

        if (cartItemRepository.count() > 0) {
            return;
        }

        List<CartItem> cartItems = objectMapper.readValue(
                new ClassPathResource("data/cart-items.json").getInputStream(),
                new TypeReference<List<CartItem>>() {}
        );

        cartItemRepository.saveAll(cartItems);

        System.out.println(cartItems.size() + " cart items inserted.");
    }

    private void loadOrders() throws Exception {

        if (orderRepository.count() > 0) {
            return;
        }

        List<Order> orders = objectMapper.readValue(
                new ClassPathResource("data/orders.json").getInputStream(),
                new TypeReference<List<Order>>() {}
        );

        orderRepository.saveAll(orders);

        System.out.println(orders.size() + " orders inserted.");
    }
}