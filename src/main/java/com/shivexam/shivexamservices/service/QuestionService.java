package com.shivexam.shivexamservices.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.shivexam.shivexamservices.entity.Question;
import com.shivexam.shivexamservices.repository.QuestionRepository;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public Question createQuestion(Question question) {
        return questionRepository.save(question);
    }

    public List<Question> getQuestionsByExamId(Long examId) {
        return questionRepository.findByExamId(examId);
    }
}