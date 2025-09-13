package com.microservices.question_service.models.dto;

import com.microservices.question_service.models.Question;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuizQuestion {
    private int id;
    private String question_title;
    private String option1;
    private String option2;
    private String option3;
    private String option4;

    public QuizQuestion(Question question) {
        this.id = question.getId();
        this.question_title = question.getQuestion_title();
        this.option1 = question.getOption1();
        this.option2 = question.getOption2();
        this.option3 = question.getOption3();
        this.option4 = question.getOption4();
    }
}
