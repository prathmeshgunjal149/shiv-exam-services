package com.shivexam.shivexamservices.controller;

import com.shivexam.shivexamservices.dto.ResultSubmission;
import com.shivexam.shivexamservices.entity.ExamAssignment;
import com.shivexam.shivexamservices.entity.ExamResult;
import com.shivexam.shivexamservices.service.AssessmentService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AssessmentController {
    private final AssessmentService assessmentService;
    public AssessmentController(AssessmentService assessmentService) { this.assessmentService = assessmentService; }

    @PostMapping("/assignments")
    public ExamAssignment assign(@RequestBody Map<String, Long> request) {
        return assessmentService.assign(request.get("examId"), request.get("studentId"));
    }
    @GetMapping("/assignments")
    public List<ExamAssignment> assignments(@RequestParam Long studentId) { return assessmentService.assignmentsForStudent(studentId); }
    @PostMapping("/results")
    public ExamResult submit(@RequestBody ResultSubmission submission) { return assessmentService.recordResult(submission); }
    @GetMapping("/results")
    public List<ExamResult> results(@RequestParam(required = false) Long studentId, @RequestParam(required = false) Long examId) {
        if (studentId != null) return assessmentService.resultsForStudent(studentId);
        if (examId != null) return assessmentService.resultsForExam(examId);
        throw new IllegalArgumentException("studentId or examId is required");
    }
}
