package com.akmart.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akmart.entity.Address;

public interface AddressRepo extends JpaRepository<Address, Long>{

}
