package com.microservices.quiz_service.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.microservices.quiz_service.controllers.ApiResponse;
import com.microservices.quiz_service.models.dto.QuizQuestion;

@FeignClient("QUESTION-SERVICE")
public interface QuestionInterface {
    @GetMapping("/api/question/generate-quiz")
    ResponseEntity<ApiResponse<List<Integer>>> getQuiz(
        @RequestParam String category, 
        @RequestParam Integer numQ
    );
    
    @GetMapping("/api/question/quiz-questions")
    ResponseEntity<ApiResponse<List<QuizQuestion>>> getQuizQuestions(
        @RequestParam List<Integer> ids
    );

    @PostMapping("/api/question/evaluate-quiz")
    public ResponseEntity<ApiResponse<Integer>> evaluateQuiz(
        @RequestParam List<Integer> ids,
        @RequestParam List<String> answers
    );
        
}