package com.newproject.aptiexbackend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.newproject.aptiexbackend.dto.QuestionUpdateRequest;
import com.newproject.aptiexbackend.model.Question;

public interface QuestionService {

	Page<Question> listQuestions(Long topicId, Pageable pageable);

	Question createQuestion(Long topicId, String questionTitle, String option1, String option2, String option3,
			String option4, String rightAnswer);
	
	Question updateQuestion(Long questionId,QuestionUpdateRequest request) ;
	
	String deleteQuestion(Long questionId);
}
