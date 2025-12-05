package com.akmart.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class MyOrderDto {

	private Long id;
	private String orderTrackingNo;
	private String razorPayOrderId;
	private String email;
	private String orderStatus;
	private Double totalPrice;
	private Integer totalQuantity;
	private String razorPayPaymentId;
	private String invoiceUrl;
	private LocalDate deliveryDate;
	private LocalDate dateCreated;
	private LocalDate lastUpdated;
	
}
