package com.akmart.service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.akmart.dto.AddressDto;
import com.akmart.dto.CustomerDto;
import com.akmart.dto.MyOrderDto;
import com.akmart.dto.OrderItemsDto;
import com.akmart.dto.PaymentCallbackDto;
import com.akmart.entity.Address;
import com.akmart.entity.Customer;
import com.akmart.entity.MyOrder;
import com.akmart.entity.OrderItems;
import com.akmart.repo.AddressRepo;
import com.akmart.repo.CustomerRepo;
import com.akmart.repo.MyOrderRepo;
import com.akmart.repo.OrderItemsRepo;
import com.akmart.request.PurchaseOrderRequest;
import com.akmart.response.PurchaseOrderResponse;

@Service
public class OrdersServiceImpl implements OrdersService{
	
	@Autowired
	private MyOrderRepo myOrderRepo;

	@Autowired
	private CustomerRepo customerRepo;
	
	@Autowired
	private OrderItemsRepo orderItemsRepo;
	
	@Autowired
	private AddressRepo addressRepo;
	
	@Autowired
	private RazorpayService razorpayService;	
	
	@Autowired
	private EmailService emailService;
	
	@Override
	public PurchaseOrderResponse createOrder(PurchaseOrderRequest orderRequest) {
			CustomerDto customerDto = orderRequest.getCustomer();
			AddressDto addressDto = orderRequest.getAddress();
			MyOrderDto myOrderDto = orderRequest.getMyOrder();
			List<OrderItemsDto> orderItemsList = orderRequest.getOrderItems();
			
			// Check customer presence in DB and save if required
			Customer c = customerRepo.findByEmail(customerDto.getEmail());
			if(c == null) {
				// TODO: InterService Communication(Feign client)
				c = new Customer();
				c.setName(customerDto.getName());
				c.setEmail(customerDto.getEmail());
				c.setPhoneNo(customerDto.getPhoneNo());
				customerRepo.save(c);
			}
			// Save address
			Address address = new Address();
			address.setHouseNo(addressDto.getHouseNo());
			address.setStreet(addressDto.getStreet());
			address.setCity(addressDto.getCity());
			address.setState(addressDto.getState());
			address.setZipCode(addressDto.getZipCode());
			address.setCustomer(c);  // association mapping
			addressRepo.save(address); 
			
			// Save Orders
			MyOrder newOrder = new MyOrder();
			String orderTrackingNo = generateOrderTrackingNo();
			newOrder.setOrderTrackingNo(orderTrackingNo); 
			
			// Create Razor pay order and order details
			com.razorpay.Order paymentOrder = razorpayService.createPaymentOrder(myOrderDto.getTotalPrice());
			
			newOrder.setRazorPayOrderId(paymentOrder.get("id"));
			newOrder.setOrderStatus(paymentOrder.get("status"));
			newOrder.setTotalPrice(myOrderDto.getTotalPrice());
			newOrder.setTotalQuantity(myOrderDto.getTotalQuantity());
			newOrder.setEmail(c.getEmail());
			
			newOrder.setCustomer(c);  // association mapping
			newOrder.setAddress(address); // association mapping
			
			myOrderRepo.save(newOrder);
			
			// save order Items
			for(OrderItemsDto itemDto: orderItemsList) {
				OrderItems item = new OrderItems();
				BeanUtils.copyProperties(itemDto, item);
				item.setId(null);
				item.setMyOrders(newOrder);
				orderItemsRepo.save(item);
			}
			
			// Prepare and return response object
			return PurchaseOrderResponse.builder()
										.razorpayOrderId(paymentOrder.get("id"))
										.orderStatus(paymentOrder.get("status"))
										.orderTrackingNumber(orderTrackingNo)
										.build();
	}
	
	@Override
	public PurchaseOrderResponse updateOrder(PaymentCallbackDto paymentCallBackDto) {
		MyOrder myOrder = myOrderRepo.findByRazorPayOrderId(paymentCallBackDto.getRazorpayOrderId());
		if(myOrder != null) {
			myOrder.setOrderStatus("CONFIRMED");
			myOrder.setDeliveryDate(LocalDate.now().plusDays(3));
			myOrder.setRazorPayPaymentId(paymentCallBackDto.getRazorpayPaymentId());
			myOrderRepo.save(myOrder);
			
			String subject = "Your Order is Confirmed";
			String body = "Thank you for choosing AK-Mart, You will receive your product before "+ myOrder.getDeliveryDate();
			
			emailService.sendEmail(myOrder.getEmail(), subject, body);
		}
		
		// Prepare and return Response
		return PurchaseOrderResponse.builder()
									.razorpayOrderId(paymentCallBackDto.getRazorpayOrderId())
									.orderStatus(myOrder.getOrderStatus())
									.orderTrackingNumber(myOrder.getOrderTrackingNo())
									.build();
	}
	
	@Override
	public List<MyOrderDto> getMyOrderByEmail(String email) {
		List<MyOrderDto> dtoList = new ArrayList<>();
		List<MyOrder> orderList = myOrderRepo.findByEmail(email);
		
		for(MyOrder myOrder : orderList) {
			MyOrderDto dto = new MyOrderDto();
			BeanUtils.copyProperties(myOrder, dto);
			dtoList.add(dto);
		}
		return dtoList;
	}
	
	@Override
	public List<OrderItemsDto> getOrderItemsById(Long id) {
		List<OrderItemsDto> dtoItemsList = new ArrayList<>();
		Optional<OrderItems> orderList = orderItemsRepo.findById(id);
		if(orderList != null) {
			OrderItemsDto itemsDto = new OrderItemsDto();
			BeanUtils.copyProperties(orderList, itemsDto);
			dtoItemsList.add(itemsDto);
		}
		return dtoItemsList;
	}
	
	//	Above method using streams()
	/*
 	@Override
	public List<OrderItemDto> getOrderItemsById(Long id) {
 		Optional<OrderItem> ordeDtoItems = orderItemRepo.findById(id);
 		List<OrderItemDto> orderItemsList = ordeDtoItems.stream().map(entityElement -> {
 			OrderItemDto orderItemDto = new OrderItemDto();
 			BeanUtils.copyProperties(entityElement, orderItemDto);
 			return orderItemDto;
 		}).collect(Collectors.toList());
 	
 		return orderItemsList;
	}				*/
	
	
	private String generateOrderTrackingNo() {
		SimpleDateFormat sdf = new SimpleDateFormat("ddMMyyyyHHmmss");
		String timestamp = sdf.format(new Date());
		String randomUuid = UUID.randomUUID().toString().substring(0,5).toUpperCase();
		// Combine timestamp and uuid to form order tracking Number
		return "OD"+timestamp+randomUuid;
	}
	
}
