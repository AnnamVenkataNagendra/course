package com.www.ihub.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.www.ihub.dto.CourseDto;
import com.www.ihub.entity.CourseEntity;
import com.www.ihub.repo.CourseRepo;

@Service
public class CourseService 
{
	
	@Autowired
	private CourseRepo repo;
	
	public CourseDto dto(CourseDto courseDTO) {
		
		CourseEntity courseEntity=new CourseEntity();
		courseEntity.setTitle(courseDTO.getTitle());
		courseEntity.setDescription(courseDTO.getDescription());
		courseEntity.setPrice(courseDTO.getPrice());
		repo.save(courseEntity);
		
		return courseDTO;
		
	}
	
	public List<CourseEntity> getAllCourseDetails()
	{
		return repo.findAll();
		
	}

	public CourseEntity getCourseId(Long id) {
		return repo.findById(id).orElseThrow(()->
		new RuntimeException("Course not found"));}
	

}
