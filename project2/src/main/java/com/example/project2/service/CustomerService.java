package com.example.project2.service;

import com.example.project2.model.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface CustomerService {
	Page<Customer> search(String q, Pageable pageable);
	Customer create(Customer customer);
	Optional<Customer> get(Long id);
	Customer update(Long id, Customer updated);
	void softDelete(Long id);
	void hardDelete(Long id);
}


