package com.shivexam.shivexamservices.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.shivexam.shivexamservices.entity.Exam;
import com.shivexam.shivexamservices.repository.ExamRepository;

@Service
public class ExamService {

    private final ExamRepository examRepository;

    public ExamService(ExamRepository examRepository) {
        this.examRepository = examRepository;
    }

    public Exam createExam(Exam exam) {
        return examRepository.save(exam);
    }

    public List<Exam> getAllExams() {
        return examRepository.findAll();
    }
}