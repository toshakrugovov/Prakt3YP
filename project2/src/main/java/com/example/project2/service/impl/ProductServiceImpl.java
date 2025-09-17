package com.example.project2.service.impl;

import com.example.project2.model.Product;
import com.example.project2.repository.ProductRepository;
import com.example.project2.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Optional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepository;

	public ProductServiceImpl(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	@Override
	public Page<Product> search(String q, Long categoryId, Long supplierId, Pageable pageable) {
		return productRepository.search(q, categoryId, supplierId, pageable);
	}

	@Override
	public Product create(Product product) {
		return productRepository.save(product);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Product> get(Long id) {
		return productRepository.findById(id).filter(p -> !p.isDeleted());
	}

	@Override
	public Product update(Long id, Product updated) {
		Product existing = get(id).orElseThrow();
		existing.setName(updated.getName());
		existing.setSku(updated.getSku());
		existing.setPrice(updated.getPrice());
		existing.setStock(updated.getStock());
		existing.setCategory(updated.getCategory());
		existing.setSupplier(updated.getSupplier());
		return productRepository.save(existing);
	}

	@Override
	public void softDelete(Long id) {
		Product existing = productRepository.findById(id).orElseThrow();
		existing.setDeleted(true);
		existing.setDeletedAt(OffsetDateTime.now());
		productRepository.save(existing);
	}

	@Override
	public void hardDelete(Long id) {
		productRepository.deleteById(id);
	}
}


