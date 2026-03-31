package com.www.ihub.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.www.ihub.entity.Customer;
import com.www.ihub.repo.CustomerRepo;

@Service
public class CustomerService implements UserDetailsService
{


	@Autowired
	private BCryptPasswordEncoder encoder;
	
	@Autowired
	private CustomerRepo repo;

	 public Long getUserIdByName(String cName) {
	        Customer customer = repo.findByCName(cName);
	        if (customer != null) {
	            return customer.getcId();
	        } else {
	            throw new RuntimeException("User not found with username: " + cName);
	        }
	    }

	
	public String customer(Customer customer) {
		
		if(customer.getcName() ==null || customer.getcName().isEmpty()) {
			return "Customer name not null or empty";
		}
		
		if(repo.existsByCName(customer.getcName())) {
			return "Customer already exists";
		}
		
		else {
			
			String name=encoder.encode(customer.getcPwd());
			
			customer.setcPwd(name);;
			
			repo.save(customer);
			
			return "Customer data saved";	
		}
		}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Customer customer=repo.findByCName(username);
		
		if(customer == null) {
			
			throw new UsernameNotFoundException("Invalied uasr name");
		}
		
		else {
			
			List<SimpleGrantedAuthority> list=
					List.of(new SimpleGrantedAuthority(customer.getcRole()));
			
			System.out.println(list);
			
			return new User(customer.getcName(), customer.getcPwd(),list);
		}	
	}

}
