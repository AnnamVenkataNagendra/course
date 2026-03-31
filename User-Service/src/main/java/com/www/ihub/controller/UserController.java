package com.www.ihub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.www.ihub.entiry.User;
import com.www.ihub.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService service;
	
	@PostMapping("/post")
	public User user(@RequestBody User user) {
		return service.user(user);
	}
	
	@GetMapping("/fetch")
	public List<User> list()
	{
		return service.list();
	}
	
	@GetMapping("/name/{emaiId}")
	public User getUserEmail(@PathVariable String emaiId)
	{
		return service.getUserEmail(emaiId);
	}
	
	@GetMapping("/fetch/{id}")
	public User getUserById(@PathVariable Long id) {
		return service.getUserById(id);
	}
	
}
