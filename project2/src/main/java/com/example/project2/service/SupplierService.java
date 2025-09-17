package com.example.project2.service;

import com.example.project2.model.Supplier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface SupplierService {
	Page<Supplier> search(String q, Pageable pageable);
	Supplier create(Supplier supplier);
	Optional<Supplier> get(Long id);
	Supplier update(Long id, Supplier updated);
	void softDelete(Long id);
	void hardDelete(Long id);
}


