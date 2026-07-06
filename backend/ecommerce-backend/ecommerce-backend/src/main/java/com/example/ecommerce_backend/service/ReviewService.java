package com.example.ecommerce_backend.service;

import com.example.ecommerce_backend.dto.ReviewRequest;
import com.example.ecommerce_backend.model.Product;
import com.example.ecommerce_backend.model.Rating;
import com.example.ecommerce_backend.model.Review;
import com.example.ecommerce_backend.repository.ProductRepository;
import com.example.ecommerce_backend.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;

    private String getCurrentUsername() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
    }

    public List<Review> getReviews(String productId) {
        return reviewRepository.findByProductId(productId);
    }

    public Review addReview(
            ReviewRequest request
    ) {

        String username =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        if(reviewRepository
                .findByUsernameAndProductId(
                        username,
                        request.getProductId()
                )
                .isPresent()) {

            throw new RuntimeException(
                    "You already reviewed this product"
            );
        }

        Review review =
                new Review();

        review.setUsername(username);
        review.setProductId(
                request.getProductId()
        );
        review.setRating(
                request.getRating()
        );
        review.setComment(
                request.getComment()
        );

        Review savedReview =
                reviewRepository.save(review);

        Product product =
                productRepository
                        .findById(
                                request.getProductId()
                        )
                        .orElseThrow();

        Rating rating =
                product.getRating();

        double totalStars =
                rating.getStars() *
                        rating.getCount();

        totalStars += request.getRating();

        int newCount =
                rating.getCount() + 1;

        double newAverage =
                totalStars / newCount;

        newAverage =
                Math.round(
                        newAverage * 2
                ) / 2.0;

        rating.setStars(newAverage);
        rating.setCount(newCount);

        product.setRating(rating);

        productRepository.save(product);

        return savedReview;
    }
}