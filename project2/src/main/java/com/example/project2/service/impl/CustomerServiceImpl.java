package com.example.project2.service.impl;

import com.example.project2.model.Customer;
import com.example.project2.repository.CustomerRepository;
import com.example.project2.service.CustomerService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Optional;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

	private final CustomerRepository customerRepository;

	public CustomerServiceImpl(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}

	@Override
	public Page<Customer> search(String q, Pageable pageable) {
		return customerRepository.search(q, pageable);
	}

	@Override
	public Customer create(Customer customer) {
		return customerRepository.save(customer);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Customer> get(Long id) {
		return customerRepository.findById(id).filter(c -> !c.isDeleted());
	}

	@Override
	public Customer update(Long id, Customer updated) {
		Customer existing = get(id).orElseThrow();
		existing.setFirstName(updated.getFirstName());
		existing.setLastName(updated.getLastName());
		existing.setEmail(updated.getEmail());
		existing.setPhone(updated.getPhone());
		existing.setAddress(updated.getAddress());
		return customerRepository.save(existing);
	}

	@Override
	public void softDelete(Long id) {
		Customer existing = customerRepository.findById(id).orElseThrow();
		existing.setDeleted(true);
		existing.setDeletedAt(OffsetDateTime.now());
		customerRepository.save(existing);
	}

	@Override
	public void hardDelete(Long id) {
		customerRepository.deleteById(id);
	}
}


