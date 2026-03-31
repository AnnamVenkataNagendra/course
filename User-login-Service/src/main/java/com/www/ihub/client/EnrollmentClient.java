package com.www.ihub.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.www.ihub.fetchdetails.EnrollmentResponseDTO;

@FeignClient(name = "enrollment-service", url = "http://localhost:9094")
public interface EnrollmentClient {

	@GetMapping("/enroll/fetch/{id}")
	EnrollmentResponseDTO enrollmentResponseDTO(@PathVariable Long id);
}
