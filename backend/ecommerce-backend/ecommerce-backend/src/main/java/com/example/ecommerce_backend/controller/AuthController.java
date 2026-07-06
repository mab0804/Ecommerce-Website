package com.example.ecommerce_backend.controller;

import com.example.ecommerce_backend.dto.AuthResponse;
import com.example.ecommerce_backend.dto.LoginRequest;
import com.example.ecommerce_backend.dto.RegisterRequest;
import com.example.ecommerce_backend.dto.SendOtpRequest;
import com.example.ecommerce_backend.model.User;
import com.example.ecommerce_backend.repository.UserRepository;
import com.example.ecommerce_backend.security.JwtUtil;
import com.example.ecommerce_backend.service.CaptchaService;
import com.example.ecommerce_backend.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final OtpService otpService;
    private final CaptchaService captchaService;



    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody RegisterRequest request
    ) {
        if(!captchaService.verify(
                request.getCaptchaToken()
        )){
            return ResponseEntity
                    .badRequest()
                    .body("Captcha verification failed");
        }

        if (userRepository.existsById(
                request.getUsername()
        )) {

            return ResponseEntity
                    .badRequest()
                    .body("Username already exists");
        }

        if (userRepository.existsByEmail(
                request.getEmail()
        )) {

            return ResponseEntity
                    .badRequest()
                    .body("Email already registered");
        }

        if (!otpService.verifyOtp(
                request.getEmail(),
                request.getOtp()
        )) {

            return ResponseEntity
                    .badRequest()
                    .body("Invalid OTP");
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .email(request.getEmail())
                .role("USER")
                .build();

        userRepository.save(user);

        return ResponseEntity.ok(
                "Registration successful"
        );
    }

    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(
            @RequestBody SendOtpRequest request
    ) {

        otpService.sendOtp(
                request.getEmail()
        );

        return ResponseEntity.ok(
                "OTP sent successfully"
        );
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request
    ) {

        if (!captchaService.verify(
                request.getCaptchaToken()
        )) {

            return ResponseEntity
                    .badRequest()
                    .body("Captcha verification failed");
        }

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String token =
                jwtUtil.generateToken(
                        request.getUsername()
                );

        return ResponseEntity.ok(
                new AuthResponse(token)
        );
    }
}