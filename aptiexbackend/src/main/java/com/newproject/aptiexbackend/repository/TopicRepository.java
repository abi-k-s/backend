package com.newproject.aptiexbackend.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.newproject.aptiexbackend.model.Category;
import com.newproject.aptiexbackend.model.Topic;

public interface TopicRepository extends JpaRepository<Topic, Long> {
	Page<Topic> findByCategory(Category category, Pageable pageable);
	
	
	@Query("SELECT t FROM Topic t JOIN t.category c " +
	           "WHERE LOWER(t.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
	           "   OR LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<Topic> searchTopicsAndCategories(String keyword);
}
