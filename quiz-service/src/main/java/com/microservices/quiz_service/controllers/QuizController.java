package com.microservices.quiz_service.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.microservices.quiz_service.models.Quiz;
import com.microservices.quiz_service.models.dto.QuizDto;
import com.microservices.quiz_service.models.dto.Response;
import com.microservices.quiz_service.services.QuizService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {
    
    @Autowired
    QuizService quizService;

    @PostMapping
    public ResponseEntity<ApiResponse<QuizDto>> createQuiz(@RequestParam String title, @RequestParam String category, @RequestParam int questionsNum) {
        Quiz quiz = quizService.createQuiz(title, category, questionsNum);
        
        return ResponseEntity.status(HttpStatus.CREATED)
        .body(
            new ApiResponse<>(
                true, 
                "Quiz created successfully", 
                new QuizDto(
                    quiz.getId(), 
                    quiz.getTitle(),
                    quiz.getCreated_at(),
                    quizService.getQuizQuestions(quiz.getQuestions())
                )
            )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<QuizDto>> renameQuiz(@PathVariable int id, @RequestParam String title) {
        Quiz quiz = quizService.renameQuiz(id, title);

        return ResponseEntity.ok(
            new ApiResponse<>(
                true, 
                "Quiz renamed successfully", 
                new QuizDto(
                    quiz.getId(), 
                    quiz.getTitle(),
                    quiz.getCreated_at(),
                    quizService.getQuizQuestions(quiz.getQuestions())
                )
            )
        );
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<Quiz>>> getAllQuizs() {
        List<Quiz> quizzes = quizService.getAllQuizs();

        return ResponseEntity.ok(
            new ApiResponse<>(
                true, 
                "All quizzes fetched successfully", 
                quizzes
            )
        );
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<QuizDto>> getQuizById(@PathVariable int id) {
        Quiz quiz = quizService.getQuizById(id);

        return ResponseEntity.ok(
            new ApiResponse<>(
                true, 
                "Quiz fetched successfully", 
                new QuizDto(
                    quiz.getId(), 
                    quiz.getTitle(),
                    quiz.getCreated_at(),
                    quizService.getQuizQuestions(quiz.getQuestions())
                )
            )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> DeleteQuiz(@PathVariable int id) {
        int deletedQuizId = quizService.deleteQuiz(id);
        
        return ResponseEntity.ok(
            new ApiResponse<>(
                true, 
                "Quiz deleted successfully", 
                "Deleted quiz id: " + deletedQuizId
            )
        );
    }

    @PostMapping("/submit")
    public ResponseEntity<ApiResponse<Integer>> submitQuiz(@RequestBody List<Response> responses) {
        int score = quizService.submitQuiz(responses);
        
        return ResponseEntity.ok(
            new ApiResponse<>(
                true, 
                "Quiz submitted successfully", 
                score
            )
        );
    }
    
}
