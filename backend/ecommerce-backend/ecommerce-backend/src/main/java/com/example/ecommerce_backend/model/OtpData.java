package com.example.ecommerce_backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OtpData {

    private String otp;

    private long expiryTime;

}