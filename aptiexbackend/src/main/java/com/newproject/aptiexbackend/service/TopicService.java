package com.newproject.aptiexbackend.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.newproject.aptiexbackend.dto.TopicUpdateRequest;
import com.newproject.aptiexbackend.model.Topic;

public interface TopicService {

	Page<Topic> listTopics(Long categoryId, Pageable pageable);

	Topic getTopicById(Long id);

	Topic createTopic(Long categoryId, String name);

	Topic updateTopic(Long topicId,TopicUpdateRequest request);

	void deleteTopic(Long topicId);
	
	List<Topic> searchTopicsAndCategories(String keyword);

}
