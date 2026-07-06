package com.example.ecommerce_backend.controller;

import com.example.ecommerce_backend.model.Product;
import com.example.ecommerce_backend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<Product> getProducts() {
        return productService.getProducts();
    }

    @GetMapping("/search")
    public List<Product> searchProducts(
            @RequestParam String keyword
    ) {

        return productService.searchProducts(keyword);
    }

    @GetMapping("/{id}")
    public Product getProduct(
            @PathVariable String id
    ) {
        return productService.getProduct(id);
    }
}
