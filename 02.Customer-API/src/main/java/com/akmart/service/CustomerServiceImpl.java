package com.akmart.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.akmart.dto.CustomerDto;
import com.akmart.dto.ResetPwdDto;
import com.akmart.entity.Customer;
import com.akmart.mapper.CustomerMapper;
import com.akmart.repo.CustomerRepo;
import com.akmart.response.AuthResponse;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepo customerRepo;
	
	@Autowired
	private BCryptPasswordEncoder pwdEncoder;
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
	private AuthenticationManager authManager;
	
	Random rdm = new Random();
	
	@Override
	public Boolean isEmailUnique(String email) {
		Customer customer = customerRepo.findByEmail(email);
		return customer == null;
	}
	
	@Override
	public Boolean register(CustomerDto customerDto) {
		String pwd = getRandomPwd();
		String encodedPwd = pwdEncoder.encode(pwd);
		Customer entity = CustomerMapper.convertToEntity(customerDto);
		entity.setPassword(encodedPwd);
		entity.setPwdUpdated("No");
		Customer savedEntity = customerRepo.save(entity);
		if(savedEntity.getId() != null) {
			String subject = "Registration Success";
			String body = "Your Login password is: "+ pwd;
			return emailService.sendEmail(customerDto.getEmail(), subject, body);
		}
		return false;
	}
	
	@Override
	public CustomerDto getCustomerByEmail(String email) {
		Customer customer = customerRepo.findByEmail(email);
		if(customer != null) {
			return CustomerMapper.convertToDTO(customer);
		}
		return null;
	}

	@Override
	public Boolean resetPwd(ResetPwdDto resetPwdDto) {
		Customer c = customerRepo.findByEmail(resetPwdDto.getEmail());
		if(c != null) {
			String newPwd = resetPwdDto.getNewPwd();
			String encodedPwd = pwdEncoder.encode(newPwd);
			c.setPassword(encodedPwd);
			c.setPwdUpdated("YES");
			customerRepo.save(c);
			return true;
		}
		return false;
	}
	
	@Override
	public AuthResponse login(CustomerDto customerDto) {
		AuthResponse response = null;
		UsernamePasswordAuthenticationToken authToken = 
		   new UsernamePasswordAuthenticationToken(customerDto.getEmail(), customerDto.getPassword());
		Authentication authenticate = authManager.authenticate(authToken);
		if(authenticate.isAuthenticated()) {
			response= new AuthResponse();
			Customer customer = customerRepo.findByEmail(customerDto.getEmail());
			response.setCustomerDto(CustomerMapper.convertToDTO(customer));
			response.setToken(""); // TODO Later
		}
		return response;
	}
	private String getRandomPwd() {
		String SALTCHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789";
		StringBuilder pwd = new StringBuilder();
		while(pwd.length() < 5) {
			int index = (int) (rdm.nextFloat() * SALTCHARS.length());
			pwd.append(SALTCHARS.charAt(index));
		}
		return pwd.toString();
	}

	@Override
	public Boolean forgotPwd(String email) {
		Customer c = customerRepo.findByEmail(email);
		if(c != null) {
			String subject ="Reset Password Request";
			String body ="temp body";
			emailService.sendEmail(email, subject, body);
			return true;
		}
		return false;
	}

}
