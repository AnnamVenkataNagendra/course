package com.www.ihub.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.www.ihub.entity.EnrollmentEntity;

@Repository
public interface EnrollmenRepo extends JpaRepository<EnrollmentEntity, Long> 
{
	

}
