package com.example.feemanagementsystem.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller

public class LoginPageController {
	Logger logger=LoggerFactory.getLogger(LoginPageController.class);


	@GetMapping("/mainLogin")
	public String showLoginPage() {
		logger.info("get login run");
		return "login";
	}
	
	@GetMapping("/forgot-password")
	public String showForgotPage() {
		logger.info("run forgpt password page");
		return "forgot-password";
	}
	@GetMapping("/showVerifyEmail")
	public String showVerifyEmailPage() {
		logger.info("run show verify email page");
		return "verifyEmail";
	}
	
}
