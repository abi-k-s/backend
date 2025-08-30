package com.newproject.aptiexbackend.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.newproject.aptiexbackend.model.Category;
import com.newproject.aptiexbackend.repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository categoryRepo;

	public CategoryServiceImpl(CategoryRepository categoryRepo) {
		this.categoryRepo = categoryRepo;

	}

	@Override
	public Page<Category> listCategories(Pageable pageable) {
		return categoryRepo.findAll(pageable);
	}

	@Override
	public Category getCategoryById(Long id) {
		Optional<Category> optional= categoryRepo.findById(id);
		Category category=null;
    	if(optional.isPresent()) {
    		category=optional.get();
    	}else {
    		throw new RuntimeException("Category not found for id : "+id);
    	}
        return category;
	}
	@Override
	@Transactional
	public Category createCategory(String name, String description) {
		Category c = new Category();
		c.setName(name);
		c.setDescription(description);
		return categoryRepo.save(c);
	}

	
	@Override
	 public Category updateCategory(Long id, Category category) {
        Category existing = getCategoryById(id);
        existing.setName(category.getName());
        existing.setDescription(category.getDescription());
        return categoryRepo.save(existing);
    }

	@Override
	public void deleteCategory(Long id) {
		Category existing = getCategoryById(id);
       
		categoryRepo.delete(existing);
		
	}

}
