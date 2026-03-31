package com.www.ihub.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.www.ihub.dto.UserDTO;

@FeignClient(name = "user-service", url = "http://localhost:9092")
public interface UserClient {

	@GetMapping("/users/fetch/{id}")
	UserDTO getUserById(@PathVariable Long id);
}
