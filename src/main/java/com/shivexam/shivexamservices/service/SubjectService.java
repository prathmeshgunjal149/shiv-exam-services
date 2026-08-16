package com.shivexam.shivexamservices.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.shivexam.shivexamservices.entity.Subject;
import com.shivexam.shivexamservices.repository.SubjectRepository;

@Service
public class SubjectService {

    private final SubjectRepository subjectRepository;

    public SubjectService(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    public Subject createSubject(Subject subject) {
        return subjectRepository.save(subject);
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }
}