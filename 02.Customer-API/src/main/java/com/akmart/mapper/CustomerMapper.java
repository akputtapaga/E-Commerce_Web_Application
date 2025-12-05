package com.akmart.mapper;

import org.modelmapper.ModelMapper;

import com.akmart.dto.CustomerDto;
import com.akmart.entity.Customer;

public class CustomerMapper {

	private static final ModelMapper mapper = new ModelMapper();
	
	public static CustomerDto convertToDTO(Customer customer) {
		return mapper.map(customer, CustomerDto.class);
	}
	
	public static Customer convertToEntity(CustomerDto customerDto) {
		return mapper.map(customerDto, Customer.class);
	}
	
}
