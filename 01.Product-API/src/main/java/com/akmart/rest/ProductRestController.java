package com.akmart.rest;

import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import com.akmart.dto.ProductCategoryDto;
import com.akmart.dto.ProductDto;
import com.akmart.response.ApiResponse;
import com.akmart.service.ProductService;

@RestController
@CrossOrigin
public class ProductRestController {

	@Autowired
	private ProductService productService;
	
	@GetMapping("/categories")
	public ResponseEntity<ApiResponse<List<ProductCategoryDto>>> fetchAllCategories(){
		System.out.println("The method is called");
		List<ProductCategoryDto> allCategories = productService.findAllCategories();
		ApiResponse<List<ProductCategoryDto>> response = new ApiResponse<>();
		if(!allCategories.isEmpty()) {
			response.setStatus(200);
			response.setMessage("Categories fetched successfully");
			response.setData(allCategories);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}else {
			response.setStatus(400);
			response.setMessage("Failed to fetch productCategories");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	@GetMapping("/products/{categoryId}")
	public ResponseEntity<ApiResponse<List<ProductDto>>> fetchAllProduct(@PathVariable Long categoryId){
		ApiResponse<List<ProductDto>> response =  new ApiResponse<>();
		System.out.println("Entered value for  categoryId:: " +categoryId);
		List<ProductDto> allProducts = productService.findProductsByCategoryId(categoryId);
		if(!allProducts.isEmpty()) {
			response.setStatus(201);
			response.setMessage("Fetched products successfully");
			response.setData(allProducts);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}else{
			response.setStatus(200);
			response.setMessage("No Products availabel");
			response.setData(Collections.emptyList());
			return new ResponseEntity<>(response, HttpStatus.OK);
		}
	}
	
	@GetMapping("/productsByName/{productName}")
	public ResponseEntity<ApiResponse<List<ProductDto>>> findByNameContaining(@PathVariable String productName){
		System.out.println("searched keyword: "+productName);
		ApiResponse<List<ProductDto>> response = new ApiResponse<>();
		List<ProductDto> byProductName = productService.findByProductName(productName);
		if(!byProductName.isEmpty()) {
			response.setStatus(201);
			response.setMessage("Products fetched successfully");
			response.setData(byProductName);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}else {
			response.setStatus(500);
			response.setMessage("Failed to fetch the products");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	} 
	
	@GetMapping("/product/{productId}")
	public ResponseEntity<ApiResponse<ProductDto>> getProduct(@PathVariable Long productId){
		ApiResponse<ProductDto> response = new ApiResponse<>();
		ProductDto product = productService.findByProductId(productId);
		if(product != null) {
			response.setStatus(200);
			response.setMessage("Product fetched successfully");
			response.setData(product);
			return new ResponseEntity<>(response, HttpStatus.OK);
		}else {
			response.setStatus(500);
			response.setMessage("Failed to fetch product");
			response.setData(null);
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}