package com.example.project2.service;

import com.example.project2.model.OrderItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface OrderItemService {
	Page<OrderItem> list(Pageable pageable);
	OrderItem create(OrderItem item);
	Optional<OrderItem> get(Long id);
	OrderItem update(Long id, OrderItem updated);
	void softDelete(Long id);
	void hardDelete(Long id);
}


