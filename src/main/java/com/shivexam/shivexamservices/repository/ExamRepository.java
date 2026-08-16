package com.shivexam.shivexamservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shivexam.shivexamservices.entity.Exam;

public interface ExamRepository extends JpaRepository<Exam, Long> {

}