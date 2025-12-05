package com.akmart.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.akmart.dto.ProductCategoryDto;
import com.akmart.dto.ProductDto;
import com.akmart.entity.Product;
import com.akmart.mapper.ProductCategoryMapper;
import com.akmart.mapper.ProductMapper;
import com.akmart.repo.ProductCategoryRepo;
import com.akmart.repo.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	private ProductRepo productRepo;
	
	@Autowired
	private ProductCategoryRepo productCategoryRepo;
	
	@Override
	public List<ProductCategoryDto> findAllCategories() {
		/*
		List<ProductCategoryDto> productCategoryDtoList = new ArrayList<>();
		List<ProductCategory> allCategories = productCategoryRepo.findAll();
		for(ProductCategory category: allCategories) {
			ProductCategoryDto productCategoryDto = ProductCategoryMapper.convertToDTO(category);
			productCategoryDtoList.add(productCategoryDto);
		}
		return productCategoryDtoList; */
		
		return productCategoryRepo.findAll()
								.stream()
								.map(ProductCategoryMapper::convertToDTO)
								.collect(Collectors.toList());
	}
	
	@Override
	public List<ProductDto> findProductsByCategoryId(Long categoryId) {
		return productRepo.findByCategoryId(categoryId)
					.stream()
					.map(ProductMapper::convertToDTO)
					.collect(Collectors.toList());
	}
	

	@Override
	public List<ProductDto> findByProductName(String productName) {
		/*
		List<Product> nameContaining = productRepo.findByNameContaining(productName);
		List<ProductDto> productDtoList = new ArrayList<>();
		for(Product product: nameContaining) {
			ProductDto convertToDTO = ProductMapper.convertToDTO(product);
			productDtoList.add(convertToDTO);
		}
		return productDtoList;    */
		
		return productRepo.findByNameContaining(productName)
							.stream()
							.map(ProductMapper::convertToDTO)
							.collect(Collectors.toList());
	}
	
	@Override
	public ProductDto findByProductId(Long productId) {
	
		Optional<Product> productById = productRepo.findById(productId);
		if(productById.isPresent()) {
			Product product = productById.get();
			ProductDto productDto = ProductMapper.convertToDTO(product);
			return productDto;
			}
		return null; 
		
	/*	return productRepo.findById(productId)
						.map(ProductMapper::convertToDTO)
						.orElse(null);
		*/
	}

	
	
}
