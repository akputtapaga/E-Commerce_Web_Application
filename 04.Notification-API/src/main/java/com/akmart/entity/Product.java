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
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String description;
	private String title;
	private Double unitPrice;
	private String imageUrl;
	private boolean active;
	private Integer unitsInStock;
	private LocalDate dateCreated;
	private LocalDate lastUpated;
	@ManyToOne
	@JoinColumn(name="category_id", nullable = false)
	private ProductCategory category;

}
