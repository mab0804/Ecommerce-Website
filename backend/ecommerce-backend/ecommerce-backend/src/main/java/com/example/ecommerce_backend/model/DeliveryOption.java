package com.example.ecommerce_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryOption {

    @Id
    private String id;

    private Integer deliveryDays;

    private Integer priceCents;
}
