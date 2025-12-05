package com.akmart.dto;

import java.sql.Date;

import lombok.Data;

@Data
public class CustomerDto {
	
	private Long id;
	private String name;
	private String email;
	private String password;
	private String pwdUpdated;
	private String phoneNo;
	private Date createdDate;
	private Date lastUpdated;
	
}
