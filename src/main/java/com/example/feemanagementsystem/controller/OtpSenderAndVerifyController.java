package com.example.feemanagementsystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.feemanagementsystem.service.OtpServiceInter;

@RestController
@RequestMapping("/otp-controller")
public class OtpSenderAndVerifyController {
	
	@Autowired
	private OtpServiceInter otpServiceInter;
	
	@PostMapping("/create-otp")
	           public ResponseEntity<String> sentOtp(@RequestParam String email) {
	        	      return otpServiceInter.generateOtp(email);
	           }      
	
	@PostMapping("/verify-otp")
	           public ResponseEntity<String> verifyOtp(@RequestParam String email,@RequestParam String otp){
	     		  return otpServiceInter.verifyOtp(email,otp);
	        		
	       	}
}
