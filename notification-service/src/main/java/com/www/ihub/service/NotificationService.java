package com.www.ihub.service;

import org.springframework.stereotype.Service;

import com.www.ihub.dto.NotificationDTO;

@Service
public class NotificationService 
{
	
	
	public void sendNotification (NotificationDTO dto) {
		
		System.out.println("Mail send:"+dto.getEmail());
		System.out.println("Message:"+dto.getMessage());
		
	}

}
