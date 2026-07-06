package com.example.ecommerce_backend.service;

import com.example.ecommerce_backend.dto.ChangePasswordRequest;
import com.example.ecommerce_backend.dto.ProfileResponse;
import com.example.ecommerce_backend.dto.UpdateProfileRequest;
import com.example.ecommerce_backend.dto.VerifyEmailChangeRequest;
import com.example.ecommerce_backend.model.Order;
import com.example.ecommerce_backend.model.User;
import com.example.ecommerce_backend.repository.OrderRepository;
import com.example.ecommerce_backend.repository.ReviewRepository;
import com.example.ecommerce_backend.repository.UserRepository;
import com.example.ecommerce_backend.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final WishlistRepository wishlistRepository;
    private final ReviewRepository reviewRepository;
    private final PasswordEncoder passwordEncoder;
    private final OtpService otpService;

    private String getCurrentUsername() {
        return SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
    }

    public ProfileResponse getProfile() {

        String username = getCurrentUsername();

        User user = userRepository.findByUsername(username);

        List<Order> orders =
                orderRepository.findByUsername(username);

        int totalSpent = 0;

        for (Order order : orders) {
            totalSpent += order.getTotalCostCents();
        }

        return new ProfileResponse(
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                orders.size(),
                wishlistRepository.findByUsername(username).size(),
                reviewRepository.findByUsername(username).size(),
                totalSpent
        );
    }

    public ProfileResponse updateProfile(
            UpdateProfileRequest request
    ) {

        User user =
                userRepository.findByUsername(
                        getCurrentUsername()
                );

        user.setEmail(
                request.getEmail()
        );

        userRepository.save(user);

        return getProfile();
    }

    public String changePassword(
            ChangePasswordRequest request
    ){

        User user =
                userRepository.findByUsername(
                        getCurrentUsername()
                );

        if(!passwordEncoder.matches(

                request.getOldPassword(),

                user.getPassword()

        )){

            throw new RuntimeException(
                    "Old password is incorrect."
            );

        }

        user.setPassword(

                passwordEncoder.encode(

                        request.getNewPassword()

                )

        );

        userRepository.save(user);

        return "Password updated successfully.";

    }

    public String sendEmailChangeOtp(
            String newEmail
    ) {

        User user = userRepository.findByUsername(
                getCurrentUsername()
        );

        String oldEmail = user.getEmail();

        otpService.sendOtp(oldEmail);

        otpService.sendOtp(newEmail);

        return "OTP sent to both email addresses.";
    }

    public String verifyEmailChange(
            VerifyEmailChangeRequest request
    ) {

        User user = userRepository.findByUsername(
                getCurrentUsername()
        );

        String oldEmail = user.getEmail();

        boolean oldValid =
                otpService.verifyOtp(
                        oldEmail,
                        request.getOldOtp()
                );

        boolean newValid =
                otpService.verifyOtp(
                        request.getNewEmail(),
                        request.getNewOtp()
                );

        if (!oldValid || !newValid) {
            throw new RuntimeException(
                    "Invalid OTP"
            );
        }

        user.setEmail(
                request.getNewEmail()
        );

        userRepository.save(user);

        return "Email updated successfully";
    }
}