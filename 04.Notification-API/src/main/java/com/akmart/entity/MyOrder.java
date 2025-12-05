package com.akmart.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class MyOrder {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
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
	@ManyToOne
	@JoinColumn(name="customer_id")
	private Customer customer;
	@ManyToOne
	@JoinColumn(name="address_id")
	private Address address;
}
