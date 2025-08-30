package com.newproject.aptiexbackend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.newproject.aptiexbackend.model.Category;

public interface CategoryService {
	Page<Category> listCategories(Pageable pageable);

	Category getCategoryById(Long id);

	Category createCategory(String name, String description);

	Category updateCategory(Long id,Category category);

	void deleteCategory(Long id);
}
