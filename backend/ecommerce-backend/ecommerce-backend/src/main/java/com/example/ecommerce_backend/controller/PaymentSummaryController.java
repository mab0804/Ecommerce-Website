package com.example.ecommerce_backend.controller;

import com.example.ecommerce_backend.service.PaymentSummaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payment-summary")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PaymentSummaryController {

    private final PaymentSummaryService paymentSummaryService;

    @GetMapping
    public Map<String, Object> getPaymentSummary() {
        return paymentSummaryService
                .getPaymentSummary();
    }
}