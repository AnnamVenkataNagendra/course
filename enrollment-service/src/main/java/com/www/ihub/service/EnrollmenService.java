package com.www.ihub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.www.ihub.client.CourseClient;
import com.www.ihub.client.NotificationClient;
import com.www.ihub.client.UserClient;
import com.www.ihub.dto.CourseDTO;
import com.www.ihub.dto.EntityEnroll;
import com.www.ihub.dto.NotificationDTO;
import com.www.ihub.dto.ResponseDTO;
import com.www.ihub.dto.UserDTO;
import com.www.ihub.entity.EnrollmentEntity;
import com.www.ihub.repo.EnrollmenRepo;

@Service
public class EnrollmenService
{
	@Autowired
	private EnrollmenRepo repo;
	
	@Autowired
	private UserClient userClient;
	
	@Autowired
	private CourseClient courseClient;
	
	@Autowired
	private NotificationClient notificationClient;
	
	
	public ResponseDTO enroll(EntityEnroll entityEnroll) {
		
	    
	    UserDTO user=userClient.getUserById(entityEnroll.getUserId());
	    if(user== null)throw new RuntimeException("User not found");
	    
	    CourseDTO course=courseClient.getCourseById(entityEnroll.getCourseId());
	    if(course== null)throw new RuntimeException("Course not found");
	    
	    
	    EnrollmentEntity saved=new EnrollmentEntity();
	    
	    saved.setUserId(user.getId());
	    
	    saved.setCourseId(entityEnroll.getCourseId());
	    
	    saved=repo.save(saved);
	    
		return new ResponseDTO(saved.getId(),user,course ,"Message") ;
	}
	
	public ResponseDTO getEnrollment(Long id) 
	{
		EnrollmentEntity entity = repo.findById(id)
		            .orElseThrow(() -> new RuntimeException("Id not found"));

		    UserDTO user = userClient.getUserById(entity.getUserId());
		    CourseDTO course = courseClient.getCourseById(entity.getCourseId());
		    
		    NotificationDTO notificationDTO=
		    		new NotificationDTO("You have successfully enrolled in"+course.getTitle(), user.getEmail());
		    
		    notificationClient.getNotificationMessage(notificationDTO);
		
		return new ResponseDTO(entity.getId(), user, course, "Notification Sent");
	}
	
}
