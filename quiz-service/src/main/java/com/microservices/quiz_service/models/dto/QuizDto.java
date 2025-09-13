package com.microservices.quiz_service.models.dto;

import java.util.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Data
@Getter
@AllArgsConstructor
public class QuizDto {
    int id;
    String title;
    Date created_at;           
    List<QuizQuestion> questions;
}
