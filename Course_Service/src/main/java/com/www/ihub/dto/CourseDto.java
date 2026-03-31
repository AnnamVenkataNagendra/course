package com.www.ihub.dto;


public class CourseDto 
{

	private String title;
	
	private String description;
	
	private long price;
	
	
	public CourseDto(String title, String description, long price) {
		super();
		this.title = title;
		this.description = description;
		this.price = price;
	}



	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public long getPrice() {
		return price;
	}

	public void setPrice(long price) {
		this.price = price;
	}
	
}
