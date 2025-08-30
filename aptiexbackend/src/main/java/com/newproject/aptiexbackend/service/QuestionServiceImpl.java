package com.newproject.aptiexbackend.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.newproject.aptiexbackend.dto.QuestionUpdateRequest;
import com.newproject.aptiexbackend.model.Question;
import com.newproject.aptiexbackend.model.Topic;
import com.newproject.aptiexbackend.repository.QuestionRepository;
import com.newproject.aptiexbackend.repository.TopicRepository;

@Service
public class QuestionServiceImpl implements QuestionService{

	private final TopicRepository topicRepo;

	private final QuestionRepository questionRepo;
	
	

	public QuestionServiceImpl(TopicRepository topicRepo, QuestionRepository questionRepo) {
		super();
		this.topicRepo = topicRepo;
		this.questionRepo = questionRepo;
	}

	@Override
	public Page<Question> listQuestions(Long topicId, Pageable pageable) {
		Topic t = topicRepo.findById(topicId).orElseThrow();

		return questionRepo.findByTopic(t, pageable);
	}

	@Override
	@Transactional
	public Question createQuestion(Long topicId, String questionTitle, String option1, String option2, String option3,
			String option4, String rightAnswer) {
		Topic t = topicRepo.findById(topicId).orElseThrow();
		Question q = new Question();
		q.setTopic(t);
		q.setQuestionTitle(questionTitle);
		q.setOption1(option1);
		q.setOption2(option2);
		q.setOption3(option3);
		q.setOption4(option4);
		q.setRightAnswer(rightAnswer);

		return questionRepo.save(q);
	}

	@Override
	public Question updateQuestion(Long questionId,QuestionUpdateRequest request) {
		Question question = questionRepo.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found with id "+ questionId));
		Topic topic = topicRepo.findById(request.getTopicId())
	            .orElseThrow(() -> new RuntimeException("Topic not found with id " + request.getTopicId()));
		question.setQuestionTitle(request.getQuestionTitle());
		question.setOption1(request.getOption1());
		question.setOption2(request.getOption2());
		question.setOption3(request.getOption3());
		question.setOption4(request.getOption4());
		question.setRightAnswer(request.getRightAnswer());
		question.setTopic(topic);
		
		return questionRepo.save(question);

	}

	@Override
	public String deleteQuestion(Long questionId) {
		questionRepo.deleteById(questionId);
		return null;
	}

}
