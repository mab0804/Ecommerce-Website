package com.example.ecommerce_backend.dto;

import lombok.Data;

@Data
public class VerifyEmailChangeRequest {

    private String newEmail;

    private String oldOtp;

    private String newOtp;
}