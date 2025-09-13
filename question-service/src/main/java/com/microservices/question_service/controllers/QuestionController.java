package com.microservices.question_service.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservices.question_service.models.Question;
import com.microservices.question_service.models.dto.QuestionDto;
import com.microservices.question_service.models.dto.QuizQuestion;
import com.microservices.question_service.services.QuestionService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @PostMapping
    public ResponseEntity<ApiResponse<Question>> addQuestion(@RequestBody QuestionDto questionDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
            new ApiResponse<>(
                true,
                "Question created successfully", 
                questionService.addQuestion(questionDto)
            )
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Question>> editQuestion(@PathVariable int id, @RequestBody QuestionDto questionDto) {
        return ResponseEntity.ok(
            new ApiResponse<>(
                true,
                "Question updated successfully", 
                questionService.editQuestion(questionDto, id)
            )
        );
    }

    
    @GetMapping
    public ResponseEntity<ApiResponse<List<Question>>> getAllQuestions() {
        return ResponseEntity.ok(
            new ApiResponse<>(
                true,
                "Questions fetched successfully", 
                questionService.getAllQuestions()
            )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Question>> getQuestionById(@PathVariable int id) {
        return ResponseEntity.ok(
            new ApiResponse<>(
                true,
                "Question fetched successfully", 
                questionService.getQuestionById(id)
            )
        );
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<Question>>> getQuestionsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(
            new ApiResponse<>(
                true,
                "Questions fetched successfully", 
                questionService.getQuestionsByCategory(category)
            )
        );
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteQuestion(@PathVariable int id) {
        int deletedQuestionId = questionService.deleteQuestion(id);
        return ResponseEntity.ok(
            new ApiResponse<>(
                true,
                "Question deleted successfully", 
                "Deleted Question id: " + deletedQuestionId
            )
        );
    }


    @GetMapping("/generate-quiz")
    public ResponseEntity<ApiResponse<List<Integer>>> getQuiz(@RequestParam String category, @RequestParam Integer numQ) {
        return ResponseEntity.ok(
            new ApiResponse<>(
                true,
                "Quiz generated successfully", 
                questionService.getQuestionsForQuiz(category, numQ)
            )
        );
    }     

    @GetMapping("/quiz-questions")
    public ResponseEntity<ApiResponse<List<QuizQuestion>>> getQuizQuestions(@RequestParam List<Integer> ids) {
        return ResponseEntity.ok(
            new ApiResponse<>(
                true,
                "Quiz questions fetched successfully", 
                questionService.getQuizQuestions(ids)
            )
        );
    }     

    @PostMapping("/evaluate-quiz")
    public ResponseEntity<ApiResponse<Integer>> evaluateQuiz(@RequestParam List<Integer> ids, @RequestParam List<String> answers) {
        return ResponseEntity.ok(
            new ApiResponse<>(
                true,
                "Quiz evaluated successfully", 
                questionService.evaluateQuiz(ids, answers)
            )
        );
    }
}

