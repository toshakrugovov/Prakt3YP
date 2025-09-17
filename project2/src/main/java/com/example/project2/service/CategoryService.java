package com.example.project2.service;

import com.example.project2.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface CategoryService {
	Page<Category> search(String q, Pageable pageable);
	Category create(Category category);
	Optional<Category> get(Long id);
	Category update(Long id, Category updated);
	void softDelete(Long id);
	void hardDelete(Long id);
}


