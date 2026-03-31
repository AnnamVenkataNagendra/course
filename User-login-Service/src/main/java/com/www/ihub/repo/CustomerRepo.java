package com.www.ihub.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.www.ihub.entity.Customer;


@Repository
public interface CustomerRepo extends JpaRepository<Customer,Long>
{
	
	public boolean existsByCName(String name);
	
	public Customer findByCName(String cName);

}
