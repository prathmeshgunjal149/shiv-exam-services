package com.shivexam.shivexamservices.repository;

import com.shivexam.shivexamservices.entity.ExamResult;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamResultRepository extends JpaRepository<ExamResult, Long> {
    List<ExamResult> findByStudentId(Long studentId);
    List<ExamResult> findByExamId(Long examId);
    boolean existsByExamIdAndStudentId(Long examId, Long studentId);
}
