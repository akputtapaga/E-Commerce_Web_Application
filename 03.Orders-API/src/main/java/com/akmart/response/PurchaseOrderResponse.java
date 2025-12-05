package com.akmart.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PurchaseOrderResponse {

	private String razorpayOrderId;
	private String orderTrackingNumber;
	private String orderStatus;
	
}
