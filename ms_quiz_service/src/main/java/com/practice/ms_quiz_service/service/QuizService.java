package com.practice.ms_quiz_service.service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.practice.ms_quiz_service.dao.QuizDao;
import com.practice.ms_quiz_service.feign.QuizInterface;
import com.practice.ms_quiz_service.model.Question;
import com.practice.ms_quiz_service.model.QuestionWrapper;
import com.practice.ms_quiz_service.model.Quiz;
import com.practice.ms_quiz_service.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


@Service
public class QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuizInterface quizInterface;

    public ResponseEntity<Quiz> createQuiz(String category, int numQ, String title) {
        List<Integer> questions = quizInterface.getQuestionsForQuiz(numQ,category).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
		quizDao.save(quiz);

        return new ResponseEntity<Quiz>(quiz, HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuiz(int id) {
        Optional<Quiz> quiz = quizDao.findById(id);
//        List<Question> questionFromDB = quiz.get().getQuestions();
//        List<QuestionWrapper> questionForUser = new ArrayList<>();
//        for(Question q: questionFromDB) {
//            QuestionWrapper qw = new QuestionWrapper(
//                    q.getId(),
//                    q.getQuestionTitle(),
//                    q.getOption1(),
//                    q.getOption2(),
//                    q.getOption3(),
//                    q.getOption4()
//            );
//            questionForUser.add(qw);
//        }
//        return new ResponseEntity<List<QuestionWrapper>>(questionForUser, HttpStatus.OK);
        return new ResponseEntity<List<QuestionWrapper>>(new ArrayList<>(), HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(int id, List<Response> responses) {
        Quiz quiz = null;
//        if(quizDao.findById(id).isPresent()){
//               quiz  = quizDao.findById(id).get();
//        }
//        assert quiz != null;
//        List<Question> questions = quiz.getQuestions();
//        int correct = 0;
//        int i = 0;
//        for(Response response: responses) {
//            if(response.getResponse().equals(questions.get(i).getAnswer())) {
//                correct++;
//            }
//            i++;
//        }
//        return new ResponseEntity<>(correct, HttpStatus.OK);
        return new ResponseEntity<>(0, HttpStatus.OK);
    }


}

