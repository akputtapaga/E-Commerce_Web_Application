package com.akmart.service;

import java.util.List;
import com.akmart.dto.MyOrderDto;
import com.akmart.dto.OrderItemsDto;
import com.akmart.dto.PaymentCallbackDto;
import com.akmart.request.PurchaseOrderRequest;
import com.akmart.response.PurchaseOrderResponse;

public interface OrdersService {
	
	public PurchaseOrderResponse createOrder(PurchaseOrderRequest orderRequest);
	public PurchaseOrderResponse updateOrder(PaymentCallbackDto paymentCallBackDto);
	public List<MyOrderDto> getMyOrderByEmail(String email);
	public List<OrderItemsDto> getOrderItemsById(Long id);

}
