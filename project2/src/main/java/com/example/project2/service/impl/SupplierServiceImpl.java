package com.example.project2.service.impl;

import com.example.project2.model.Supplier;
import com.example.project2.repository.SupplierRepository;
import com.example.project2.service.SupplierService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Optional;

@Service
@Transactional
public class SupplierServiceImpl implements SupplierService {

	private final SupplierRepository supplierRepository;

	public SupplierServiceImpl(SupplierRepository supplierRepository) {
		this.supplierRepository = supplierRepository;
	}

	@Override
	public Page<Supplier> search(String q, Pageable pageable) {
		return supplierRepository.search(q, pageable);
	}

	@Override
	public Supplier create(Supplier supplier) {
		return supplierRepository.save(supplier);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Supplier> get(Long id) {
		return supplierRepository.findById(id).filter(s -> !s.isDeleted());
	}

	@Override
	public Supplier update(Long id, Supplier updated) {
		Supplier existing = get(id).orElseThrow();
		existing.setName(updated.getName());
		existing.setEmail(updated.getEmail());
		existing.setPhone(updated.getPhone());
		existing.setAddress(updated.getAddress());
		existing.setInn(updated.getInn());
		return supplierRepository.save(existing);
	}

	@Override
	public void softDelete(Long id) {
		Supplier existing = supplierRepository.findById(id).orElseThrow();
		existing.setDeleted(true);
		existing.setDeletedAt(OffsetDateTime.now());
		supplierRepository.save(existing);
	}

	@Override
	public void hardDelete(Long id) {
		supplierRepository.deleteById(id);
	}
}


