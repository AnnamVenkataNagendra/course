package com.www.ihub.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.www.ihub.entiry.User;
import com.www.ihub.repo.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository repository;
	
	public User user(User user) {
		return repository.save(user);
	}
	
	public User getUserEmail(String name) {
		
		Optional<User> optional=repository.findByName(name);
		if(optional.isPresent()) {
			return optional.get();
		}
		else {
			return optional.orElseThrow(()->
			new RuntimeException("User not found"));
		}
		
	}
	
	public List<User> list()
	{
		return repository.findAll();
	}
	
	public User getUserById(Long id) {
	    return repository.findById(id)
	            .orElseThrow(() -> new RuntimeException("User not found"));
	}
}
