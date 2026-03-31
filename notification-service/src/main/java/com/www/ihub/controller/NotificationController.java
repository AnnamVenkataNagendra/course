package com.www.ihub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.www.ihub.dto.NotificationDTO;
import com.www.ihub.service.NotificationService;

@RestController
@RequestMapping("/message")
public class NotificationController 
{
	
	@Autowired
	private NotificationService notificationService;
	
	@PostMapping("/send")
	public void send(@RequestBody NotificationDTO notificationDTO ) {
		notificationService.sendNotification(notificationDTO);
		
	}

}
