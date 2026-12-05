package com.aurelia.banking.dto;

public record OtpLoginResponse(
        String message,
        String phoneNumber,
        String demoOtp
) {
}