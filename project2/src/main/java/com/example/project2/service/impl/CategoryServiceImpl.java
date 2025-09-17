package com.example.project2.service.impl;

import com.example.project2.model.Category;
import com.example.project2.repository.CategoryRepository;
import com.example.project2.service.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Optional;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository categoryRepository;

	public CategoryServiceImpl(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	@Override
	public Page<Category> search(String q, Pageable pageable) {
		return categoryRepository.search(q, pageable);
	}

	@Override
	public Category create(Category category) {
		return categoryRepository.save(category);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Category> get(Long id) {
		return categoryRepository.findById(id).filter(c -> !c.isDeleted());
	}

	@Override
	public Category update(Long id, Category updated) {
		Category existing = get(id).orElseThrow();
		existing.setName(updated.getName());
		existing.setDescription(updated.getDescription());
		return categoryRepository.save(existing);
	}

	@Override
	public void softDelete(Long id) {
		Category existing = categoryRepository.findById(id).orElseThrow();
		existing.setDeleted(true);
		existing.setDeletedAt(OffsetDateTime.now());
		categoryRepository.save(existing);
	}

	@Override
	public void hardDelete(Long id) {
		categoryRepository.deleteById(id);
	}
}


