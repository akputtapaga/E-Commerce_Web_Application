package com.akmart.mapper;

import org.modelmapper.ModelMapper;

import com.akmart.dto.ProductDto;
import com.akmart.entity.Product;

public class ProductMapper {
	
	public static final ModelMapper modelMapper = new ModelMapper();
	
	public static ProductDto convertToDTO(Product product) {
		return modelMapper.map(product, ProductDto.class);
	}
	
	public static Product convertToEntity(ProductDto productDto) {
		return modelMapper.map(productDto, Product.class);
	}

}
