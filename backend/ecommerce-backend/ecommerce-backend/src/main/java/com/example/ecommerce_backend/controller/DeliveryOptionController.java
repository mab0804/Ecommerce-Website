package com.example.ecommerce_backend.controller;

import com.example.ecommerce_backend.model.DeliveryOption;
import com.example.ecommerce_backend.service.DeliveryOptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/delivery-options")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DeliveryOptionController {

    private final DeliveryOptionService deliveryOptionService;

    @GetMapping
    public List<?> getDeliveryOptions(
            @RequestParam(required = false) String expand
    ) {

        List<DeliveryOption> options =
                deliveryOptionService.getDeliveryOptions();

        if (!"estimatedDeliveryTime".equals(expand)) {
            return options;
        }

        List<Map<String, Object>> response = new ArrayList<>();

        for (DeliveryOption option : options) {

            Map<String, Object> map = new HashMap<>();

            map.put("id", option.getId());
            map.put("deliveryDays", option.getDeliveryDays());
            map.put("priceCents", option.getPriceCents());

            long estimatedDeliveryTime =
                    System.currentTimeMillis()
                            + option.getDeliveryDays()
                            * 24L * 60 * 60 * 1000;

            map.put(
                    "estimatedDeliveryTimeMs",
                    estimatedDeliveryTime
            );

            response.add(map);
        }

        return response;
    }
}