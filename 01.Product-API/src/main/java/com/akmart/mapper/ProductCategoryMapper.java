package com.akmart.mapper;

import org.modelmapper.ModelMapper;

import com.akmart.dto.ProductCategoryDto;
import com.akmart.entity.ProductCategory;

public class ProductCategoryMapper {

	public static final ModelMapper modelMapper = new ModelMapper();
	
	public static ProductCategoryDto convertToDTO(ProductCategory productCategory) {
		return modelMapper.map(productCategory, ProductCategoryDto.class);
	}
	
	public static ProductCategory convertToEntity(ProductCategoryDto productCategoryDto) {
		return modelMapper.map(productCategoryDto, ProductCategory.class);
	}
}
