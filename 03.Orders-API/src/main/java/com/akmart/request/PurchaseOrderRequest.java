package com.akmart.request;

import java.util.List;

import com.akmart.dto.AddressDto;
import com.akmart.dto.CustomerDto;
import com.akmart.dto.MyOrderDto;
import com.akmart.dto.OrderItemsDto;

import lombok.Data;

@Data
public class PurchaseOrderRequest {

	private CustomerDto customer;
	private AddressDto address;
	private MyOrderDto myOrder;
	private List<OrderItemsDto> orderItems;
	
}
