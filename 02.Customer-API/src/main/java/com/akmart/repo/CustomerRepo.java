package com.akmart.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akmart.entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Integer>{

	public Customer findByEmail(String email);
}
