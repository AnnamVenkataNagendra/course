package com.www.ihub.dto;

public class ResponseDTO
{
	
	private Long enrollmentId;
	
	private UserDTO user;
	
	private CourseDTO  course;
	
	private String message;
	
	public ResponseDTO() {}


	public ResponseDTO(Long enrollmentId, UserDTO user, CourseDTO course, String message) {
		super();
		this.enrollmentId = enrollmentId;
		this.user = user;
		this.course = course;
		this.message = message;
	}

	public Long getEnrollmentId() {
		return enrollmentId;
	}

	public void setEnrollmentId(Long enrollmentId) {
		this.enrollmentId = enrollmentId;
	}

	public UserDTO getUser() {
		return user;
	}

	public void setUser(UserDTO user) {
		this.user = user;
	}

	public CourseDTO getCourse() {
		return course;
	}

	public void setCourse(CourseDTO course) {
		this.course = course;
	}


	public String getMessage() {
		return message;
	}


	public void setMessage(String message) {
		this.message = message;
	}
	
	
}
