package com.example.project2.repository;

import com.example.project2.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoryRepository extends JpaRepository<Category, Long> {

	@Query(value = "SELECT * FROM categories WHERE deleted = false AND (:q IS NULL OR LOWER(name) LIKE LOWER(CONCAT('%', :q, '%')))", 
			countQuery = "SELECT COUNT(*) FROM categories WHERE deleted = false AND (:q IS NULL OR LOWER(name) LIKE LOWER(CONCAT('%', :q, '%')))",
			nativeQuery = true)
	Page<Category> search(@Param("q") String q, Pageable pageable);
}


