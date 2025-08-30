package com.newproject.aptiexbackend.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.newproject.aptiexbackend.dto.CommonDtos.IdResponse;
import com.newproject.aptiexbackend.dto.TopicUpdateRequest;
import com.newproject.aptiexbackend.model.Topic;
import com.newproject.aptiexbackend.service.TopicService;

@RestController
@RequestMapping("/topic")
@Validated
public class TopicController {
	
	private final TopicService topicService;

	public TopicController(TopicService topicService) {
		
		this.topicService = topicService;
	}

	@GetMapping("/list")
	public Page<Topic> topics(@RequestParam Long categoryId, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "20") int size) {
		return topicService.listTopics(categoryId, PageRequest.of(page, size));
	}
	
	@PostMapping("/create")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> createTopic(@RequestParam Long categoryId, @RequestParam String name) {
		var t = topicService.createTopic(categoryId, name);
		return ResponseEntity.ok(new IdResponse(t.getId()));
	}

	@PutMapping("/update/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Topic> updateTopic(@PathVariable Long id, @RequestBody TopicUpdateRequest request) {
		
		Topic updated = topicService.updateTopic(id, request);
		return  ResponseEntity.ok(updated);
	}

	@DeleteMapping("/delete/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> deleteTopic(@PathVariable Long id) {
		topicService.deleteTopic(id);
		return ResponseEntity.ok("Topic deleted successfully");
	}

	
	@GetMapping("/search")
	public ResponseEntity<List<Topic>> search(@RequestParam String keyword){
		System.out.println("Searching with "+keyword);
		List<Topic> word=topicService.searchTopicsAndCategories(keyword);
		return new ResponseEntity<>(word,HttpStatus.OK);
	}
}
