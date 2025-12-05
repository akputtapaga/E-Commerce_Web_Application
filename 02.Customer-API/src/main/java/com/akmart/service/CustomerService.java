package com.akmart.service;

import com.akmart.dto.CustomerDto;
import com.akmart.dto.ResetPwdDto;
import com.akmart.response.AuthResponse;

public interface CustomerService {

	public Boolean isEmailUnique(String email);
	public Boolean register(CustomerDto customerDto);
	public CustomerDto getCustomerByEmail(String email);
	public Boolean resetPwd(ResetPwdDto resetPwdDto);
	public AuthResponse login(CustomerDto customerDto);
	public Boolean forgotPwd(String email);
	
}