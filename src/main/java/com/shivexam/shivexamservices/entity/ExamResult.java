package com.shivexam.shivexamservices.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class ExamResult {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long examId;
    private Long studentId;
    private int score;
    private int totalQuestions;
    private double percentage;
    private String status;
    private LocalDateTime submittedAt = LocalDateTime.now();

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Long getExamId() { return examId; } public void setExamId(Long examId) { this.examId = examId; }
    public Long getStudentId() { return studentId; } public void setStudentId(Long studentId) { this.studentId = studentId; }
    public int getScore() { return score; } public void setScore(int score) { this.score = score; }
    public int getTotalQuestions() { return totalQuestions; } public void setTotalQuestions(int totalQuestions) { this.totalQuestions = totalQuestions; }
    public double getPercentage() { return percentage; } public void setPercentage(double percentage) { this.percentage = percentage; }
    public String getStatus() { return status; } public void setStatus(String status) { this.status = status; }
    public LocalDateTime getSubmittedAt() { return submittedAt; } public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }
}
