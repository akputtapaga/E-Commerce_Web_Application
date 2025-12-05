package com.akmart.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class MyOrderDto {

	private Long orderId;
	private String  orderTrackingNo;
	private String razorPayOrderId; // payment initiated
	private String email;
	private String orderStatus;
	private Double totalPrice;
	private Integer totalQuantity;
	private String razorPayPaymentId; // payment completed
	private String invoiceUrl;
	private LocalDate deliveryDate;
}
