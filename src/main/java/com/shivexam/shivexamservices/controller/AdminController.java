package com.shivexam.shivexamservices.controller;

import com.shivexam.shivexamservices.repository.ExamAssignmentRepository;
import com.shivexam.shivexamservices.repository.ExamRepository;
import com.shivexam.shivexamservices.repository.ExamResultRepository;
import com.shivexam.shivexamservices.repository.StudentRepository;
import com.shivexam.shivexamservices.repository.TeacherRepository;
import java.util.Map;
import java.util.List;
import com.shivexam.shivexamservices.entity.Student;
import com.shivexam.shivexamservices.entity.Teacher;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final StudentRepository students; private final TeacherRepository teachers; private final ExamRepository exams;
    private final ExamAssignmentRepository assignments; private final ExamResultRepository results;
    public AdminController(StudentRepository students, TeacherRepository teachers, ExamRepository exams, ExamAssignmentRepository assignments, ExamResultRepository results) {
        this.students = students; this.teachers = teachers; this.exams = exams; this.assignments = assignments; this.results = results;
    }
    @GetMapping("/summary")
    public Map<String, Long> summary() {
        long passed = results.findAll().stream().filter(r -> "PASS".equals(r.getStatus())).count();
        return Map.of("students", students.count(), "teachers", teachers.count(), "exams", exams.count(), "assignments", assignments.count(), "results", results.count(), "passed", passed);
    }

    @GetMapping("/students")
    public List<Student> getStudents() { return students.findAll(); }

    @GetMapping("/teachers")
    public List<Teacher> getTeachers() { return teachers.findAll(); }
}
