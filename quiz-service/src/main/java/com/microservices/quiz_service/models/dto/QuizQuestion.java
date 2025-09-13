package com.microservices.quiz_service.models.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
public class QuizQuestion {
    private int id;
    private String question_title;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
}