package com.example.ecommerce_backend.service;

import com.example.ecommerce_backend.model.*;
import com.example.ecommerce_backend.repository.CartItemRepository;
import com.example.ecommerce_backend.repository.OrderRepository;
import com.example.ecommerce_backend.repository.ProductRepository;
import com.example.ecommerce_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartItemRepository cartRepository;
    private final UserRepository userRepository;
    private final JavaMailSender mailSender;
    private final ProductRepository productRepository;

    private String getCurrentUsername() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
    }

    public List<Order> getOrders() {
        return orderRepository.findByUsername(
                getCurrentUsername()
        );
    }

    public Order saveOrder(Order order) {
        order.setUsername(getCurrentUsername());
        return orderRepository.save(order);
    }

    public Order updateOrderStatus(
            String orderId,
            String status
    ) {

        Order order = orderRepository
                .findById(orderId)
                .orElseThrow();

        order.setStatus(status);

        return orderRepository.save(order);
    }

    public Order createOrder() {

        String username = getCurrentUsername();

        List<CartItem> cartItems =
                cartRepository.findByUsername(username);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        List<OrderProduct> orderProducts = new ArrayList<>();

        int totalCost = 0;

        for (CartItem cartItem : cartItems) {

            Product product = productRepository
                    .findById(cartItem.getProductId())
                    .orElseThrow(() ->
                            new RuntimeException("Product not found"));

            OrderProduct orderProduct = new OrderProduct();

            orderProduct.setProductId(
                    cartItem.getProductId()
            );

            orderProduct.setProductName(
                    product.getName()
            );

            orderProduct.setQuantity(
                    cartItem.getQuantity()
            );

            orderProduct.setEstimatedDeliveryTimeMs(
                    System.currentTimeMillis()
                            + (3L * 24 * 60 * 60 * 1000)
            );

            orderProducts.add(orderProduct);

            totalCost +=
                    product.getPriceCents()
                            * cartItem.getQuantity();
        }

        Order order = new Order();

        String orderId =
                "SB-" +
                        java.time.LocalDate.now()
                                .format(
                                        java.time.format.DateTimeFormatter
                                                .ofPattern("yyMMdd")
                                ) +
                        "-" +
                        (int) (Math.random() * 900000 + 100000);

        order.setId(orderId);

        order.setUsername(username);

        order.setOrderTimeMs(
                System.currentTimeMillis()
        );

        order.setTotalCostCents(totalCost);

        order.setProducts(orderProducts);

        order.setStatus("PLACED");

        Order savedOrder =
                orderRepository.save(order);

        User user = userRepository
                .findByUsername(username);

        String email = user.getEmail();

        try {
            sendEmail(email, savedOrder);
        } catch (Exception e) {
            System.out.println(
                    "Email sending failed: "
                            + e.getMessage()
            );
        }

        cartRepository.deleteAll(cartItems);

        return savedOrder;
    }

    @Async
    private void sendEmail(
            String email,
            Order savedOrder
    ) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(email);

        message.setSubject(
                "Order Confirmation - Your SpongeBob Store Order Has Been Received"
        );

        StringBuilder content =
                new StringBuilder();

        content.append("Dear ")
                .append(savedOrder.getUsername())
                .append(",\n\n");

        content.append(
                "Thank you for choosing SpongeBob Store.\n\n"
        );

        content.append(
                "We are pleased to confirm that we have successfully received your order and it is now being processed by our fulfillment team.\n\n"
        );

        content.append(
                "==================================================\n"
        );
        content.append(
                "                 ORDER SUMMARY\n"
        );
        content.append(
                "==================================================\n"
        );

        content.append("Order ID       : ")
                .append(savedOrder.getId())
                .append("\n");

        content.append("Order Date     : ")
                .append(
                        new java.util.Date(
                                savedOrder.getOrderTimeMs()
                        )
                )
                .append("\n");

        content.append("Total Amount   : $")
                .append(
                        savedOrder.getTotalCostCents() / 100.0
                )
                .append("\n\n");

        content.append("Items Ordered:\n\n");

        for (OrderProduct product :
                savedOrder.getProducts()) {

            content.append("• Product Name : ")
                    .append(
                            product.getProductName()
                    )
                    .append("\n");

            content.append("  Quantity     : ")
                    .append(
                            product.getQuantity()
                    )
                    .append("\n");

            content.append(
                            "  Estimated Delivery : "
                    )
                    .append(
                            new java.util.Date(
                                    product.getEstimatedDeliveryTimeMs()
                            )
                    )
                    .append("\n\n");
        }

        content.append(
                "==================================================\n\n"
        );

        content.append(
                "Your order is currently under processing and will be shipped shortly.\n"
        );

        content.append(
                "You can monitor the status of your purchase anytime from the 'My Orders' section of your account.\n\n"
        );

        content.append(
                "If you require any assistance regarding your order, our customer support team will be happy to help.\n\n"
        );

        content.append(
                "Thank you once again for shopping with SpongeBob Store.\n"
        );

        content.append(
                "We appreciate your trust and look forward to serving you again.\n\n"
        );

        content.append(
                "Warm Regards,\n"
        );

        content.append(
                "Customer Experience Team\n"
        );

        content.append(
                "SpongeBob Store\n"
        );

        content.append(
                "support@spongebobstore.com\n"
        );

        content.append(
                "+91 9344251768\n"
        );

        message.setText(
                content.toString()
        );

        mailSender.send(message);
    }
}