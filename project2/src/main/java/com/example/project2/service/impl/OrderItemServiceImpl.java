package com.example.project2.service.impl;

import com.example.project2.model.OrderItem;
import com.example.project2.repository.OrderItemRepository;
import com.example.project2.service.OrderItemService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Optional;

@Service
@Transactional
public class OrderItemServiceImpl implements OrderItemService {

	private final OrderItemRepository orderItemRepository;

	public OrderItemServiceImpl(OrderItemRepository orderItemRepository) {
		this.orderItemRepository = orderItemRepository;
	}

	@Override
	public Page<OrderItem> list(Pageable pageable) {
		return orderItemRepository.search(pageable);
	}

	@Override
	public OrderItem create(OrderItem item) {
		return orderItemRepository.save(item);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<OrderItem> get(Long id) {
		return orderItemRepository.findById(id).filter(i -> !i.isDeleted());
	}

	@Override
	public OrderItem update(Long id, OrderItem updated) {
		OrderItem existing = get(id).orElseThrow();
		existing.setOrder(updated.getOrder());
		existing.setProduct(updated.getProduct());
		existing.setQuantity(updated.getQuantity());
		existing.setUnitPrice(updated.getUnitPrice());
		return orderItemRepository.save(existing);
	}

	@Override
	public void softDelete(Long id) {
		OrderItem existing = orderItemRepository.findById(id).orElseThrow();
		existing.setDeleted(true);
		existing.setDeletedAt(OffsetDateTime.now());
		orderItemRepository.save(existing);
	}

	@Override
	public void hardDelete(Long id) {
		orderItemRepository.deleteById(id);
	}
}


