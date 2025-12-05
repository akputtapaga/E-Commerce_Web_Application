package com.akmart.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akmart.entity.ProductCategory;

public interface ProductCategoryRepo extends JpaRepository<ProductCategory, Long>{

}
