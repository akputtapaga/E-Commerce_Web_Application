package com.akmart.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.akmart.dto.MyOrderDto;
import com.akmart.dto.OrderItemsDto;
import com.akmart.dto.PaymentCallbackDto;
import com.akmart.request.PurchaseOrderRequest;
import com.akmart.response.ApiResponse;
import com.akmart.response.PurchaseOrderResponse;
import com.akmart.service.OrdersServiceImpl;

@RestController
@CrossOrigin
public class MyOrderRestController {

	private final OrdersServiceImpl orderService;
	
	public MyOrderRestController(OrdersServiceImpl orderService) {
		this.orderService = orderService;
	}
	
	@PostMapping("/order")
	public ResponseEntity<ApiResponse<PurchaseOrderResponse>> createOrder(@RequestBody PurchaseOrderRequest request){
		ApiResponse<PurchaseOrderResponse> response = new ApiResponse<>();
		PurchaseOrderResponse orderResp = orderService.createOrder(request);
		if(orderResp != null) {
			response.setStatus(201);
			response.setMessage("Order created");
			response.setData(orderResp);
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		}else {
			response.setStatus(400);
			response.setMessage("Failed to create order");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PutMapping("/order")
	public ResponseEntity<ApiResponse<PurchaseOrderResponse>> updateOrder(@RequestBody PaymentCallbackDto request){
		ApiResponse<PurchaseOrderResponse> response = new ApiResponse<>();
		PurchaseOrderResponse orderResp = orderService.updateOrder(request);
		if(orderResp != null) {
			response.setStatus(200);
			response.setMessage("Order updated");
			response.setData(orderResp);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}else {
			response.setStatus(400);
			response.setMessage("Failed to update the order");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/order/{email}")
	public ResponseEntity<ApiResponse<List<MyOrderDto>>> getOrders(@PathVariable String email){
		ApiResponse<List<MyOrderDto>> response = new ApiResponse<>();
		List<MyOrderDto> orderResp = orderService.getMyOrderByEmail(email);
		if(orderResp != null) {
			response.setStatus(200);
			response.setMessage("Orders fetched");
			response.setData(orderResp);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}else {
			response.setStatus(500);
			response.setMessage("Failed to fetch the Orders");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	
	}
	
	@GetMapping("/orders/{orderId}")
	public ResponseEntity<ApiResponse<List<OrderItemsDto>>> getOrderItems(@PathVariable Long orderId){
		ApiResponse<List<OrderItemsDto>> response = new ApiResponse<>();
		List<OrderItemsDto> orderResp = orderService.getOrderItemsById(orderId);
		if(orderResp != null) {
			response.setStatus(200);
			response.setMessage("Order Items list generated");
			response.setData(orderResp);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}else {
			response.setStatus(500);
			response.setMessage("No records found");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
}