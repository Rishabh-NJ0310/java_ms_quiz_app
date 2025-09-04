package com.practice.ms_quiz_service.controller;

import java.util.List;

import com.practice.ms_quiz_service.model.QuestionWrapper;
import com.practice.ms_quiz_service.model.Quiz;
import com.practice.ms_quiz_service.model.Response;
import com.practice.ms_quiz_service.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/quiz")
public class QuizController {

    QuizService qs = null;

    @GetMapping("/create")
    public ResponseEntity<Quiz> createQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam String title){
        return qs.createQuiz(category, numQ, title);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(@RequestParam int id){
        return qs.getQuiz(id);
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable int id, @RequestBody List<Response> Response){
        return qs.calculateResult(id,Response);
    }
}
