package com.www.ihub.dto;

public class NotificationDTO
{
	
    private String message;
	
	private String email;
	
	public NotificationDTO() {}

	public NotificationDTO(String message, String email) {
		super();
		this.message = message;
		this.email = email;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}


}
