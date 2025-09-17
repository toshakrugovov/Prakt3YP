package com.example.project2.repository;

import com.example.project2.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

	@Query(value = "SELECT * FROM products WHERE deleted = false AND (:q IS NULL OR LOWER(name) LIKE LOWER(CONCAT('%', :q, '%')) OR LOWER(sku) LIKE LOWER(CONCAT('%', :q, '%'))) AND (:categoryId IS NULL OR category_id = :categoryId) AND (:supplierId IS NULL OR supplier_id = :supplierId)", 
			countQuery = "SELECT COUNT(*) FROM products WHERE deleted = false AND (:q IS NULL OR LOWER(name) LIKE LOWER(CONCAT('%', :q, '%')) OR LOWER(sku) LIKE LOWER(CONCAT('%', :q, '%'))) AND (:categoryId IS NULL OR category_id = :categoryId) AND (:supplierId IS NULL OR supplier_id = :supplierId)",
			nativeQuery = true)
	Page<Product> search(@Param("q") String q,
	                   @Param("categoryId") Long categoryId,
	                   @Param("supplierId") Long supplierId,
	                   Pageable pageable);
}


