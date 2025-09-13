package com.microservices.question_service.models.dto;

import lombok.Setter;

import lombok.Getter;

@Getter
@Setter
public class QuestionDto {
    private String question_title;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String right_answer;    
    private String difficulti_level;    
    private String category;  
}
