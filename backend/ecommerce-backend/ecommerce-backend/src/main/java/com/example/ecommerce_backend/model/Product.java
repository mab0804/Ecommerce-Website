package com.example.ecommerce_backend.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    private String id;

    private String image;

    private String name;

    @Embedded
    private Rating rating;

    private Integer priceCents;

    @ElementCollection
    private List<String> keywords;
}
