package com.www.ihub.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.www.ihub.entiry.User;



@Repository
public interface UserRepository extends JpaRepository<User, Integer> 
{
	Optional<User>findByName(String name);

}
