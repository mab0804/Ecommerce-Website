package com.example.ecommerce_backend.dto;

import lombok.Data;

@Data
public class SendOtpRequest {
    private String email;
    private String captchaToken;
}
