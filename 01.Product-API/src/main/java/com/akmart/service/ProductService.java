package com.akmart.service;

import java.util.List;

import com.akmart.dto.ProductCategoryDto;
import com.akmart.dto.ProductDto;

public interface ProductService {

	public List<ProductCategoryDto> findAllCategories();
	
	public List<ProductDto> findProductsByCategoryId(Long categoryId);
	
	public List<ProductDto> findByProductName(String productName);
	
	public ProductDto findByProductId(Long productId);
}
