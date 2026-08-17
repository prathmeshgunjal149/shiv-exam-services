package com.shivexam.shivexamservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shivexam.shivexamservices.entity.Exam;
import java.util.List;

public interface ExamRepository extends JpaRepository<Exam, Long> {
    List<Exam> findByTeacherId(Long teacherId);
}
