package com.example.feemanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootVersion;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class FeemanagementsystemApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(FeemanagementsystemApplication.class, args);
		System.out.println("Spring Boot Version: " + SpringBootVersion.getVersion());
	}

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
		return builder.sources(FeemanagementsystemApplication.class);
	}
}
