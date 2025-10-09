package com.example.feemanagementsystem.service;

import org.springframework.http.ResponseEntity;

public interface OtpServiceInter {

ResponseEntity<String>generateOtp(String email);

ResponseEntity<String> verifyOtp(String email, String otp);
	
	
	

}
