package com.kunash.pharmacy.service;

import com.kunash.pharmacy.dto.request.OtpVerificationDto;

public interface OtpService {

    void sendOtpEmail(String email);      // Add email method

    boolean verifyEmailOtp(OtpVerificationDto otpVerificationDto);    // Add email verification

    // Add this method to OtpService interface
    boolean validateOtpWithoutMarkingUsed(OtpVerificationDto otpVerificationDto);

}
