package com.www.ihub.controller;

import java.util.HashMap;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.www.ihub.client.EnrollmentClient;
import com.www.ihub.dto.LoginRequest;

import com.www.ihub.entity.Customer;
import com.www.ihub.fetchdetails.EnrollmentResponseDTO;
import com.www.ihub.service.CustomerService;
import com.www.ihub.token.CustomerToken;

@RestController
@RequestMapping("/user")
public class CustomerController 
{
	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private AuthenticationManager authentication;
	
	@Autowired
	private CustomerToken customerToken;
	
	@Autowired
	private EnrollmentClient enrollmentClient;

  
	@PostMapping("/register")
	public ResponseEntity<String> customer(@RequestBody Customer customer) {
		
		String success=customerService.customer(customer);
		
		System.out.println(success);
		
		if(success!=null) {
			
			return new ResponseEntity<>(success, HttpStatus.CREATED);
		}
		else{
			return new ResponseEntity<>(success, HttpStatus.BAD_REQUEST); 
		}	
	}

	
	@PostMapping("/login")
	public ResponseEntity<?> entity(@RequestBody LoginRequest req)
	{
		UsernamePasswordAuthenticationToken token=
				new UsernamePasswordAuthenticationToken(req.getcName(), req.getcPwd());
		
		Authentication auth=authentication.authenticate(token);
		
		if(auth.isAuthenticated()) {
		
			User user=(User)auth.getPrincipal();
			
			String username = user.getUsername();
				
			String jwt = customerToken.generateToken(username);
			
			Long custId=customerService.getUserIdByName(req.getcName());
		
			EnrollmentResponseDTO enrollments = enrollmentClient.enrollmentResponseDTO(custId);
			Map<String, Object> response=new HashMap<>();
			  response.put("token", jwt); 
		      response.put("enrollments", enrollments);
		      
		      return ResponseEntity.ok(response);
			 
		}
		else {
			 return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
		 }
	}
	
	@GetMapping("/message")
	public String string()
	{
		return "Welcome To Jwt";
	}
	
}
