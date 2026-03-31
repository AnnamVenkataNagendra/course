package com.www.ihub.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.www.ihub.dto.CourseDTO;

@FeignClient(name = "course-service", url = "http://localhost:9093")
public interface CourseClient 
{
	@GetMapping("/course/{id}")
	CourseDTO getCourseById(@PathVariable Long id);

}
