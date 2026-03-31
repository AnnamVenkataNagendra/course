package com.www.ihub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.www.ihub.dto.EntityEnroll;
import com.www.ihub.service.EnrollmenService;

@RestController
@RequestMapping("/enroll")
public class EnrollmenController
{
	
	@Autowired
	private EnrollmenService service;
	
	@PostMapping("/post")
	public ResponseEntity<?> responseEntity(@RequestBody EntityEnroll enrollmenEntity)
	{
		return new ResponseEntity<>(service.enroll(enrollmenEntity), HttpStatus.OK);
		
	}
	
	@GetMapping("/fetch/{id}")
	public ResponseEntity<?> responseEntity(@PathVariable Long id){
		return new ResponseEntity<>(service.getEnrollment(id), HttpStatus.OK);
	}

}
