package com.shivexam.shivexamservices.dto;

public class ResultSubmission {
    private Long examId;
    private Long studentId;
    private int score;
    private int totalQuestions;

    public Long getExamId() { return examId; } public void setExamId(Long examId) { this.examId = examId; }
    public Long getStudentId() { return studentId; } public void setStudentId(Long studentId) { this.studentId = studentId; }
    public int getScore() { return score; } public void setScore(int score) { this.score = score; }
    public int getTotalQuestions() { return totalQuestions; } public void setTotalQuestions(int totalQuestions) { this.totalQuestions = totalQuestions; }
}
