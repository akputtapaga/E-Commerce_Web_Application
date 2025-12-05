package com.akmart.dto;

import lombok.Data;

@Data
public class OrderItemsDto {

	private Long id;
	private String productName;
	private Integer quantity;
	private Double unitPrice;
	private String imageUrl;
	
}
