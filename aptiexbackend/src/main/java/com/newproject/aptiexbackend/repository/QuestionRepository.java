package com.newproject.aptiexbackend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.newproject.aptiexbackend.model.Question;
import com.newproject.aptiexbackend.model.Topic;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    Page<Question> findByTopic(Topic topic, Pageable pageable);
}
