package com.example.org;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.org")
public class GymSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(GymSpringBootApplication.class, args);
	}

}
