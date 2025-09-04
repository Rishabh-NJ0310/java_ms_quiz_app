package com.practice.ms_quiz_service.dao;

import com.practice.ms_quiz_service.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface QuizDao extends JpaRepository<Quiz, Integer> {

    Optional<Quiz> findById(int id);
}
