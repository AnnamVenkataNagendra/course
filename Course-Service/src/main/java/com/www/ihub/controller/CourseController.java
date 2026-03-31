package com.www.ihub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.www.ihub.dto.CourseDto;
import com.www.ihub.entity.CourseEntity;
import com.www.ihub.service.CourseService;

@RestController
@RequestMapping("/course")
public class CourseController
{
	@Autowired
	private CourseService courseService;
	
	@PostMapping("/post")
	public ResponseEntity<CourseDto>entity(@RequestBody CourseDto dto){
		CourseDto courseDto=courseService.dto(dto);
		return new ResponseEntity<CourseDto>(courseDto, HttpStatus.OK);
		
	}
	
	@GetMapping("/fetch")
	public ResponseEntity<List<CourseEntity>>responseEntity()
	{
		List<CourseEntity> course=courseService.getAllCourseDetails();
		
		return new ResponseEntity<List<CourseEntity>>(course, HttpStatus.OK);
	}

	@GetMapping("/{id}")
	public CourseEntity getCourseId(@PathVariable Long id) {
		return courseService.getCourseId(id);
	}
	
}
