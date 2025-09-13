package com.microservices.question_service.models;

import java.util.Date;

import com.microservices.question_service.models.dto.QuestionDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@Entity
@Getter
@NoArgsConstructor
@Table(name = "question")
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String question_title;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String right_answer;    
    private String difficulti_level;    
    private String category;  
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date created_at = new Date();
    
    @Temporal(TemporalType.TIMESTAMP)
    private Date updated_at;

    public Question(QuestionDto dto) {
        this.question_title = dto.getQuestion_title();
        this.option1 = dto.getOption1();
        this.option2 = dto.getOption2();
        this.option3 = dto.getOption3();
        this.option4 = dto.getOption4();
        this.right_answer = dto.getRight_answer();    
        this.difficulti_level = dto.getDifficulti_level();    
        this.category = dto.getCategory();  
    }
}
