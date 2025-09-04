package com.practice.ms_question_service.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.practice.ms_question_service.dao.QuestionDao;
import com.practice.ms_question_service.model.Question;
import com.practice.ms_question_service.model.QuestionWrapper;
import com.practice.ms_question_service.model.Response;

@Service
public class QuestionService {

    @Autowired
    QuestionDao qd;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(qd.findAll(), HttpStatus.OK);
        }catch(Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<Question> insertOne(Question q) {
        try {
            return new ResponseEntity<>(qd.saveAndFlush(q), HttpStatus.CREATED);
        }catch(Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new Question(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<List<Question>> getAllQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(qd.findByCategory(category), HttpStatus.OK);
        }catch(Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(Integer numQ, String category) {
        List<Integer> questions = new ArrayList<>();
        try{
            List<Integer> questionData = qd.findRandomQuestionByCategory(numQ, category);
            questions = questionData.stream().limit(numQ).collect(Collectors.toList());
        }catch(Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
        List<QuestionWrapper> questions = new ArrayList<>();
        try{
            List<Question> questionData = new ArrayList<>();
            for(Integer id: questionIds){
                questionData.add(qd.findById(id).get());
            }
            for(Question q: questionData){
                QuestionWrapper wrapper = new QuestionWrapper(
                        q.getId(),
                        q.getQuestionTitle(),
                        q.getOption1(),
                        q.getOption2(),
                        q.getOption3(),
                        q.getOption4()
                );
                questions.add(wrapper);
            }
        }catch(Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> response) {
        int correctScore = 0;
        try{
            for(Response r: response){
                Question question = qd.findById(r.getId().intValue()).get();
                if(r.getResponse().equals(question.getAnswer())){
                    correctScore++;
                }
            }
        }catch(Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(0, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(correctScore, HttpStatus.OK);
    }
}
