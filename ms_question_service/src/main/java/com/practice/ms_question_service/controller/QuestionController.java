package com.practice.ms_question_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practice.ms_question_service.model.Question;
import com.practice.ms_question_service.model.QuestionWrapper;
import com.practice.ms_question_service.model.Response;
import com.practice.ms_question_service.service.QuestionService;

@RestController
@RequestMapping("questions")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("/health")
    public String healthCheck() {
        return "Server is running";
    }


    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getAllQuestionsByCategory(@PathVariable String topic) {
        return questionService.getAllQuestionsByCategory(topic);
    }

    @PostMapping("add")
    public ResponseEntity<Question> insertQuestion(@RequestBody Question data) {
        System.out.println("Received data : " + data.toString());
        return questionService.insertOne(data);
    }

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam Integer numQ, @RequestParam String category){
        return questionService.getQuestionsForQuiz(numQ, category);
    }

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds) {
        return questionService.getQuestionsFromId(questionIds);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> response){
        return questionService.getScore(response);
    }
}
