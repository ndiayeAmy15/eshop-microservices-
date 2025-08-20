package com.shopMS.category_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.shopMS.category_service")

public class CategoryServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(CategoryServiceApplication.class, args);
		System.out.println("tout retrouve ");
	}
}
