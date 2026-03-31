package com.www.ihub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {
	    "com.www.ihub",
	    "com.example.authservice.service"
	})
@EnableFeignClients
public class UserLoginService {

	public static void main(String[] args) {
		SpringApplication.run(UserLoginService.class, args);
		System.out.println("Welcome To Spring Boot Application");
	
		        String a = "Hello";
		        String b = "World";

		        a = a + b;
		        b = a.substring(0, a.length() - b.length());
		        a = a.substring(b.length());

		        System.out.println("a = " + a);
		        System.out.println("b = " + b);
		 
	}

}
