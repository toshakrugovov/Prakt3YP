package com.example.project2.repository;

import com.example.project2.model.OrderItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

	@Query(value = "SELECT * FROM order_items WHERE deleted = false", 
			countQuery = "SELECT COUNT(*) FROM order_items WHERE deleted = false",
			nativeQuery = true)
	Page<OrderItem> search(Pageable pageable);
}


