package com.example.project2.repository;

import com.example.project2.model.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

	@Query(value = "SELECT * FROM customers WHERE deleted = false AND (:q IS NULL OR LOWER(first_name) LIKE LOWER(CONCAT('%', :q, '%')) OR LOWER(last_name) LIKE LOWER(CONCAT('%', :q, '%')) OR LOWER(email) LIKE LOWER(CONCAT('%', :q, '%')))", 
			countQuery = "SELECT COUNT(*) FROM customers WHERE deleted = false AND (:q IS NULL OR LOWER(first_name) LIKE LOWER(CONCAT('%', :q, '%')) OR LOWER(last_name) LIKE LOWER(CONCAT('%', :q, '%')) OR LOWER(email) LIKE LOWER(CONCAT('%', :q, '%')))",
			nativeQuery = true)
	Page<Customer> search(@Param("q") String q, Pageable pageable);
}


