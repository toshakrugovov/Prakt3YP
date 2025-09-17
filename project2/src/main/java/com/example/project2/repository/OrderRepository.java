package com.example.project2.repository;

import com.example.project2.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderRepository extends JpaRepository<Order, Long> {

	@Query(value = "SELECT * FROM orders WHERE deleted = false AND (:q IS NULL OR LOWER(status) LIKE LOWER(CONCAT('%', :q, '%')))", 
			countQuery = "SELECT COUNT(*) FROM orders WHERE deleted = false AND (:q IS NULL OR LOWER(status) LIKE LOWER(CONCAT('%', :q, '%')))",
			nativeQuery = true)
	Page<Order> search(@Param("q") String q, Pageable pageable);
}


