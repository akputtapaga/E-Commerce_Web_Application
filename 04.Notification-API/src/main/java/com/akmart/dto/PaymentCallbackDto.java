package com.akmart.dto;

import lombok.Data;

@Data
public class PaymentCallbackDto {

	private String razorpayOrderId;
	private String razorpayPaymentId;
	private String razorpaySignature;
	
}
