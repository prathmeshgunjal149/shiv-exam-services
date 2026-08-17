package com.shivexam.shivexamservices.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shivexam.shivexamservices.dto.LoginResponse;
import com.shivexam.shivexamservices.entity.Student;
import com.shivexam.shivexamservices.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/register")
    public Student registerStudent(@RequestBody Student student) {

        return studentService.registerStudent(student);
    }

    @GetMapping
    public java.util.List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }


    @PostMapping("/login")
    public LoginResponse loginStudent(
            @RequestBody Student student) {

        Student loggedInStudent =
                studentService.loginStudent(
                        student.getEmail(),
                        student.getPassword()
                );


        return new LoginResponse(
                "Login successful",
                "STUDENT",
                loggedInStudent.getId(),
                loggedInStudent.getName()
        );
    }
}
