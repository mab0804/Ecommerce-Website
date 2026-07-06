package com.example.ecommerce_backend.controller;

import com.example.ecommerce_backend.dto.*;
import com.example.ecommerce_backend.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping
    public ProfileResponse getProfile() {
        return profileService.getProfile();
    }

    @PutMapping
    public ProfileResponse updateProfile(
            @RequestBody
            UpdateProfileRequest request
    ){

        return profileService
                .updateProfile(request);

    }

    @PutMapping("/change-password")
    public String changePassword(

            @RequestBody
            ChangePasswordRequest request

    ){

        return profileService
                .changePassword(request);

    }

    @PostMapping("/send-email-change-otp")
    public String sendEmailChangeOtp(
            @RequestBody EmailChangeRequest request
    ) {

        return profileService
                .sendEmailChangeOtp(
                        request.getNewEmail()
                );
    }

    @PostMapping("/verify-email-change")
    public String verifyEmailChange(
            @RequestBody
            VerifyEmailChangeRequest request
    ) {

        return profileService
                .verifyEmailChange(
                        request
                );
    }
}