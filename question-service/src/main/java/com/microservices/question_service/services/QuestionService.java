package com.microservices.question_service.services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.microservices.question_service.Repositories.QuestionRepository;
import com.microservices.question_service.models.Question;
import com.microservices.question_service.models.dto.QuestionDto;
import com.microservices.question_service.models.dto.QuizQuestion;

@Service
public class QuestionService {
    @Autowired
    QuestionRepository questionRepository;

    public Question addQuestion(QuestionDto questionDto) {
        return questionRepository.save(new Question(questionDto));
    }

    public Question editQuestion(QuestionDto dto, int id) {
        Question question = this.getQuestionById(id);
        question.setQuestion_title(dto.getQuestion_title());
        question.setOption1(dto.getQuestion_title());
        question.setOption2(dto.getOption2());
        question.setOption3(dto.getOption3());
        question.setOption4(dto.getOption4());
        question.setCategory(dto.getCategory());
        question.setDifficulti_level(dto.getDifficulti_level());
        question.setRight_answer(dto.getRight_answer());
        
        question.setUpdated_at(new Date());

        return questionRepository.save(question);
    }

    public Question getQuestionById(int id) {
        return questionRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question with id " + id + " not found"));
    }

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    public List<Question> getQuestionsByCategory(String category) {
        return questionRepository.findByCategory(category);
    }

    public int deleteQuestion(int id) {
        Question question = this.getQuestionById(id);
        questionRepository.delete(question);
        return question.getId();
    }
    
    
    public List<Integer> getQuestionsForQuiz(String category, int numQ) {
        List<Integer> questions = questionRepository.findRandomQuestionsByCategory(category, numQ); 
        return questions;
    }

    public List<QuizQuestion> getQuizQuestions(List<Integer> ids) {
        List<QuizQuestion> quizQuestions = new ArrayList<>();

        for (int id : ids)
            quizQuestions.add(new QuizQuestion(this.getQuestionById(id)));

        return quizQuestions;
    }

    public int evaluateQuiz(List<Integer> ids, List<String> answers) {
        int score = 0;

        for (int i = 0; i < ids.size(); i++) 
            if (this.getQuestionById(ids.get(i)).getRight_answer().equalsIgnoreCase(answers.get(i))) 
                score++;

        return score;
    }

}
