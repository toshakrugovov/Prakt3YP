package com.example.project2.service;

import com.example.project2.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ProductService {
	Page<Product> search(String q, Long categoryId, Long supplierId, Pageable pageable);
	Product create(Product product);
	Optional<Product> get(Long id);
	Product update(Long id, Product updated);
	void softDelete(Long id);
	void hardDelete(Long id);
}


