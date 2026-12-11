package com.example.dental_management;

import java.security.SecureRandom;
import java.util.Base64;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DentalManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(DentalManagementApplication.class, args);
		 byte[] secret = new byte[32];

	        new SecureRandom().nextBytes(secret);

	        System.out.println(
	            Base64.getEncoder().encodeToString(secret)
	        );
	}

}
