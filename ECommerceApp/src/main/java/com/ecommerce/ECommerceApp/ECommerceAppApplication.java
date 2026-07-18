package com.ecommerce.ECommerceApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ECommerceAppApplication {
	public static void main(String[] args) {
//		SpringApplication.run(ECommerceAppApplication.class, args);
		ApplicationContext context =
				SpringApplication.run(ECommerceAppApplication.class, args);
	}

}
