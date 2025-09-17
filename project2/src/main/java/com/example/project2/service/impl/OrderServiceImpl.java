package com.example.project2.service.impl;

import com.example.project2.model.Order;
import com.example.project2.repository.OrderRepository;
import com.example.project2.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Optional;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

	private final OrderRepository orderRepository;

	public OrderServiceImpl(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}

	@Override
	public Page<Order> search(String q, Pageable pageable) {
		return orderRepository.search(q, pageable);
	}

	@Override
	public Order create(Order order) {
		order.setDeleted(false);
		if (order.getOrderDate() == null) {
			order.setOrderDate(OffsetDateTime.now());
		}
		return orderRepository.save(order);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Order> get(Long id) {
		return orderRepository.findById(id)
				.filter(order -> !order.isDeleted());
	}

	@Override
	public Order update(Long id, Order updated) {
		Order existing = get(id).orElseThrow();
		existing.setCustomer(updated.getCustomer());
		existing.setOrderDate(updated.getOrderDate());
		existing.setStatus(updated.getStatus());
		existing.setTotalAmount(updated.getTotalAmount());
		return orderRepository.save(existing);
	}

	@Override
	public void softDelete(Long id) {
		Order order = orderRepository.findById(id).orElseThrow();
		order.setDeleted(true);
		order.setDeletedAt(OffsetDateTime.now());
		orderRepository.save(order);
	}

	@Override
	public void hardDelete(Long id) {
		orderRepository.deleteById(id);
	}
}
