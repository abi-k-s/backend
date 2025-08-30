package com.newproject.aptiexbackend.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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
import com.newproject.aptiexbackend.dto.QuestionUpdateRequest;
import com.newproject.aptiexbackend.model.Question;
import com.newproject.aptiexbackend.service.QuestionService;

@RestController
@RequestMapping("/question")
@Validated
public class QuestionController {
	private final QuestionService questionService;

	public QuestionController(QuestionService questionService) {
		super();
		this.questionService = questionService;
	}

	@GetMapping("/list")
	public Page<Question> questions(@RequestParam Long topicId, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "20") int size) {
		return questionService.listQuestions(topicId, PageRequest.of(page, size));
	}

	@PostMapping("/create")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> createQuestion(@RequestParam Long topicId, @RequestParam String questionTitle,
			@RequestParam String option1, @RequestParam String option2, @RequestParam String option3,
			@RequestParam String option4, @RequestParam String rightAnswer) {
		var q = questionService.createQuestion(topicId, questionTitle, option1, option2, option3, option4, rightAnswer);
		return ResponseEntity.ok(new IdResponse(q.getId()));
	}

	@PutMapping("update/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Question> updateQuestion(@PathVariable Long id,
			@Validated @RequestBody QuestionUpdateRequest request) {
		Question updated = questionService.updateQuestion(id, request);
		return ResponseEntity.ok(updated);

	}

	@DeleteMapping("delete/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> deleteQuestion(@PathVariable Long id) {
		questionService.deleteQuestion(id);
		return ResponseEntity.ok("Question deleted successfully");
	}


}
