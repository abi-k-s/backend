package com.newproject.aptiexbackend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.newproject.aptiexbackend.dto.TopicUpdateRequest;
import com.newproject.aptiexbackend.exception.ResourceNotFoundException;
import com.newproject.aptiexbackend.model.Category;
import com.newproject.aptiexbackend.model.Topic;
import com.newproject.aptiexbackend.repository.CategoryRepository;
import com.newproject.aptiexbackend.repository.TopicRepository;

@Service
public class TopicServiceImpl implements TopicService {

	private final TopicRepository topicRepo;
	private final CategoryRepository categoryRepo;

	public TopicServiceImpl(TopicRepository topicRepo, CategoryRepository categoryRepo) {

		this.topicRepo = topicRepo;
		this.categoryRepo =categoryRepo;
	}

	@Override
	public Page<Topic> listTopics(Long categoryId, Pageable pageable) {
		Category c = categoryRepo.findById(categoryId).orElseThrow();
		return topicRepo.findByCategory(c, pageable);
	}
	@Override
	public Topic getTopicById(Long id) {
		Optional<Topic> optional= topicRepo.findById(id);
		Topic topic=null;
    	if(optional.isPresent()) {
    		topic=optional.get();
    	}else {
    		throw  new ResourceNotFoundException("Topic with ID " + id + " not found");
    	}
        return topic;
	}
	
	@Override
	@Transactional
	public Topic createTopic(Long categoryId, String name) {
		Category c = categoryRepo.findById(categoryId).orElseThrow();
		Topic t = new Topic();
		t.setCategory(c);
		t.setName(name);
		return topicRepo.save(t);
	}

	@Override
	public Topic updateTopic(Long topicId,TopicUpdateRequest request) {
		Topic topic = topicRepo.findById(topicId)
                .orElseThrow(() -> new RuntimeException("Topic not found"));

        topic.setName(request.getName());

        if (request.getCategoryId() != null) {
            Category category = categoryRepo.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            topic.setCategory(category);
        }

        return topicRepo.save(topic);
	}

	@Override
	public void deleteTopic(Long topicId) {
		Topic existing = getTopicById(topicId);
	       
		topicRepo.delete(existing);
	}

	public List<Topic> searchTopicsAndCategories(String keyword) {

		return topicRepo.searchTopicsAndCategories(keyword);
	}

}
