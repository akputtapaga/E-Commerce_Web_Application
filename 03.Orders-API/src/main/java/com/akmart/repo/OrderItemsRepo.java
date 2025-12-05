package com.akmart.repo;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.akmart.entity.OrderItems;

public interface OrderItemsRepo extends JpaRepository<OrderItems, Long>{
	
	public Optional<OrderItems> findById(Long id);

}
