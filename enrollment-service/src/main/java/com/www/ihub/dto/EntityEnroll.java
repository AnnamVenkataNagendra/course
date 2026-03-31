package com.www.ihub.dto;

public class EntityEnroll {

	private Long courseId;
	
	private Long userId;

	public EntityEnroll() {
		super();
		
	}

	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}
	
}
