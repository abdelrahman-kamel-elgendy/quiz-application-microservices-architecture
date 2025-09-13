package com.microservices.quiz_service.services;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.microservices.quiz_service.feign.QuestionInterface;
import com.microservices.quiz_service.models.Quiz;
import com.microservices.quiz_service.models.dto.QuizQuestion;
import com.microservices.quiz_service.models.dto.Response;
import com.microservices.quiz_service.repositories.QuizRepository;

@Service
public class QuizService {
    @Autowired
    QuizRepository quizRepository;

    @Autowired
    QuestionInterface questionInterface;

    public Quiz createQuiz(String title, String category, int questionsNum) {
        List<Integer> questions = questionInterface.getQuiz(category, questionsNum).getBody().getData();    
        
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestions(questions);
        return quiz = quizRepository.save(quiz);
    }
    
    public Quiz getQuizById(int id) {
        return quizRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz with id " + id + " not found"));
    }

    public List<Quiz> getAllQuizs() {
        return quizRepository.findAll();
    }

    public Quiz renameQuiz(int id, String title) {
        Quiz quiz = this.getQuizById(id);

        quiz.setTitle(title);
        quiz.setUpdated_at(new Date());

        return quizRepository.save(quiz);
    }

    public int deleteQuiz(int id) {
        Quiz quiz = this.getQuizById(id);
        quizRepository.delete(quiz);
        return quiz.getId();
    }

    public List<QuizQuestion> getQuizQuestions(List<Integer> questionIds) {
        return questionInterface.getQuizQuestions(questionIds).getBody().getData();
    }
    
    public int submitQuiz(List<Response> responses) {
        List<Integer> ids = responses.stream().map(Response::getId).toList();
        List<String> answers = responses.stream().map(Response::getResponse).toList();
        
        return questionInterface.evaluateQuiz(ids, answers).getBody().getData();
    }   
}
