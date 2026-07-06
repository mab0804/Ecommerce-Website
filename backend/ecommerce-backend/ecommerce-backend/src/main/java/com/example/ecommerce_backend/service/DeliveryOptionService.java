package com.example.ecommerce_backend.service;

import com.example.ecommerce_backend.model.DeliveryOption;
import com.example.ecommerce_backend.repository.DeliveryOptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeliveryOptionService {

    private final DeliveryOptionRepository deliveryOptionRepository;

    public List<DeliveryOption> getDeliveryOptions() {
        return deliveryOptionRepository.findAll();
    }
}