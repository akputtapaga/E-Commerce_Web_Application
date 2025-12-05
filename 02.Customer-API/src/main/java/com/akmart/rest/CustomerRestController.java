package com.akmart.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.akmart.dto.CustomerDto;
import com.akmart.dto.ResetPwdDto;
import com.akmart.response.ApiResponse;
import com.akmart.response.AuthResponse;
import com.akmart.service.CustomerService;

@RestController
public class CustomerRestController {

	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private BCryptPasswordEncoder pwdEncoder;

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<String>> register(@RequestBody CustomerDto customerDto){
		ApiResponse<String> response = new ApiResponse<>();
		Boolean emailUnique = customerService.isEmailUnique(customerDto.getEmail());
		if(!emailUnique) {
			response.setStatus(400);
			response.setMessage("Failed");
			response.setData("Duplicate Email");
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
		Boolean register = customerService.register(customerDto);
		if(register) {
			response.setStatus(201);
			response.setMessage("Success");
			response.setData("Registration success");
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		}else {
			response.setStatus(500);
			response.setMessage("Failed");
			response.setData("Registration failed");
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody CustomerDto customerDto){
		ApiResponse<AuthResponse> response = new ApiResponse<>();
		AuthResponse authResp = customerService.login(customerDto);
		if(authResp != null) {
			response.setStatus(200);
			response.setMessage("Login Success");
			response.setData(authResp);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}else {
			response.setStatus(500);
			response.setMessage("Login failed");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
		
	}
	
	@PostMapping("/reset-pwd")
	public ResponseEntity<ApiResponse<String>> resetPwd(@RequestBody ResetPwdDto resetPwdDto){
		ApiResponse<String> response = new ApiResponse<>();
		CustomerDto c = customerService.getCustomerByEmail(resetPwdDto.getEmail());
		if(!pwdEncoder.matches(resetPwdDto.getOldPwd(), c.getPassword())) {
			response.setStatus(400);
			response.setMessage("Failed");
			response.setData("Current password is Incorrect");
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
		Boolean status = customerService.resetPwd(resetPwdDto);
		if(status) {
			response.setStatus(200);
			response.setMessage("Success");
			response.setData("Password Updated");
			return new ResponseEntity<>(response, HttpStatus.OK);
		}else {
			response.setStatus(500);
			response.setMessage("Failed");
			response.setData("Failed to reset password");
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/forgot-pwd/{email}")
	public ResponseEntity<ApiResponse<String>> forgotPwd(@PathVariable String email){
		ApiResponse<String> response = new ApiResponse<>();
		Boolean forgotPwd = customerService.forgotPwd(email);
		if(forgotPwd) {
			response.setStatus(200);
			response.setMessage("Success");
			response.setData("Email send to reset password");
			return new ResponseEntity<>(response, HttpStatus.OK);
		}else {
			response.setStatus(400);
			response.setMessage("Failed");
			response.setData("No Account found");
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}
	}
	
}