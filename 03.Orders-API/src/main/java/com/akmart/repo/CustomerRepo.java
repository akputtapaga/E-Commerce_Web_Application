package com.akmart.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akmart.entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Long>{

	public Customer findByEmail(String email);
	
}
