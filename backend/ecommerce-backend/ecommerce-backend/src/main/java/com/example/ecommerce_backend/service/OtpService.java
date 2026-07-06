package com.example.ecommerce_backend.service;

import com.example.ecommerce_backend.model.OtpData;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final JavaMailSender mailSender;

    private final Map<String, OtpData> otpStorage =
            new ConcurrentHashMap<>();

    public void sendOtp(String email) {

        String otp = String.valueOf(
                (int)(Math.random() * 900000) + 100000
        );

        otpStorage.put(
                email,
                new OtpData(
                        otp,
                        System.currentTimeMillis()
                                + 5 * 60 * 1000
                )
        );

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(email);
        message.setSubject(
                "Your SpongeBob Store Verification Code"
        );

        message.setText(
                "Your verification code is: "
                        + otp +
                        "\n\nThis code will expire in 5 minutes."
        );

        mailSender.send(message);
    }

    public boolean verifyOtp(
            String email,
            String otp
    ){

        OtpData data = otpStorage.get(email);

        if(data==null){
            return false;
        }

        if(System.currentTimeMillis()>data.getExpiryTime()){

            otpStorage.remove(email);

            return false;
        }

        boolean valid =
                data.getOtp().equals(otp);

        if(valid){
            otpStorage.remove(email);
        }

        return valid;

    }
}
