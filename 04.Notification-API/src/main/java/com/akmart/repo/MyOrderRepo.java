package com.akmart.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.akmart.entity.MyOrder;

public interface MyOrderRepo extends JpaRepository<MyOrder, Long>{

	public MyOrder findByRazorPayOrderId(String razorPayOrderId);
	public List<MyOrder> findByEmail(String email);
	
}
