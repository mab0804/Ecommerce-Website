package com.example.ecommerce_backend.controller;

import com.example.ecommerce_backend.dto.ReviewRequest;
import com.example.ecommerce_backend.model.Review;
import com.example.ecommerce_backend.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping("/{productId}")
    public List<Review> getReviews(
            @PathVariable String productId
    ) {

        return reviewService.getReviews(productId);
    }

    @PostMapping
    public Review addReview(
            @Valid @RequestBody ReviewRequest request
    ) {
        return reviewService.addReview(request);
    }
}