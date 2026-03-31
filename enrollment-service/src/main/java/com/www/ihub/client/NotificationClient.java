package com.www.ihub.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.www.ihub.dto.NotificationDTO;

@FeignClient(name = "notification-service", url = "http://localhost:9095")
public interface NotificationClient {

	@PostMapping("/message/send")
	void getNotificationMessage(@RequestBody NotificationDTO notificationDTO);
	
}
