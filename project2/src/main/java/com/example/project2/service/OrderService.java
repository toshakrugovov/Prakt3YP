package com.example.project2.service;

import com.example.project2.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface OrderService {
	Page<Order> search(String q, Pageable pageable);
	Order create(Order order);
	Optional<Order> get(Long id);
	Order update(Long id, Order updated);
	void softDelete(Long id);
	void hardDelete(Long id);
}


