package com.shivexam.shivexamservices.service;

import com.shivexam.shivexamservices.dto.ResultSubmission;
import com.shivexam.shivexamservices.entity.Exam;
import com.shivexam.shivexamservices.entity.ExamAssignment;
import com.shivexam.shivexamservices.entity.ExamResult;
import com.shivexam.shivexamservices.repository.ExamAssignmentRepository;
import com.shivexam.shivexamservices.repository.ExamRepository;
import com.shivexam.shivexamservices.repository.ExamResultRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AssessmentService {
    private final ExamAssignmentRepository assignmentRepository;
    private final ExamResultRepository resultRepository;
    private final ExamRepository examRepository;

    public AssessmentService(ExamAssignmentRepository assignmentRepository, ExamResultRepository resultRepository, ExamRepository examRepository) {
        this.assignmentRepository = assignmentRepository;
        this.resultRepository = resultRepository;
        this.examRepository = examRepository;
    }

    public ExamAssignment assign(Long examId, Long studentId) {
        if (!examRepository.existsById(examId)) throw new IllegalArgumentException("Exam not found");
        if (assignmentRepository.existsByExamIdAndStudentId(examId, studentId)) throw new IllegalArgumentException("This exam is already assigned to the student");
        ExamAssignment assignment = new ExamAssignment();
        assignment.setExamId(examId); assignment.setStudentId(studentId);
        return assignmentRepository.save(assignment);
    }

    public List<ExamAssignment> assignmentsForStudent(Long studentId) { return assignmentRepository.findByStudentId(studentId); }
    public List<ExamResult> resultsForStudent(Long studentId) { return resultRepository.findByStudentId(studentId); }
    public List<ExamResult> resultsForExam(Long examId) { return resultRepository.findByExamId(examId); }

    public ExamResult recordResult(ResultSubmission submission) {
        if (submission.getExamId() == null || submission.getStudentId() == null || submission.getTotalQuestions() < 1)
            throw new IllegalArgumentException("Exam, student and question total are required");
        if (resultRepository.existsByExamIdAndStudentId(submission.getExamId(), submission.getStudentId()))
            throw new IllegalArgumentException("This exam has already been submitted");
        Exam exam = examRepository.findById(submission.getExamId()).orElseThrow(() -> new IllegalArgumentException("Exam not found"));
        ExamResult result = new ExamResult();
        result.setExamId(submission.getExamId()); result.setStudentId(submission.getStudentId());
        result.setScore(Math.max(0, Math.min(submission.getScore(), submission.getTotalQuestions())));
        result.setTotalQuestions(submission.getTotalQuestions());
        result.setPercentage((result.getScore() * 100.0) / result.getTotalQuestions());
        result.setStatus(result.getPercentage() >= exam.getPassPercentage() ? "PASS" : "FAIL");
        return resultRepository.save(result);
    }
}
