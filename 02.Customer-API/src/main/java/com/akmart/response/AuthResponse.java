package com.akmart.response;

import com.akmart.dto.CustomerDto;

import lombok.Data;

@Data
public class AuthResponse {

	private CustomerDto customerDto;
	private String token;

}
