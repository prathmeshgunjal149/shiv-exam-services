package com.shivexam.shivexamservices.repository;

import com.shivexam.shivexamservices.entity.ExamAssignment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamAssignmentRepository extends JpaRepository<ExamAssignment, Long> {
    List<ExamAssignment> findByStudentId(Long studentId);
    boolean existsByExamIdAndStudentId(Long examId, Long studentId);
}
