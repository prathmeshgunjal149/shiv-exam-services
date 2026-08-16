package com.shivexam.shivexamservices.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shivexam.shivexamservices.dto.LoginResponse;
import com.shivexam.shivexamservices.entity.Teacher;
import com.shivexam.shivexamservices.service.TeacherService;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }


    // Create Teacher

    @PostMapping
    public Teacher createTeacher(@RequestBody Teacher teacher) {

        return teacherService.createTeacher(teacher);
    }


    // Get All Teachers

    @GetMapping
    public List<Teacher> getAllTeachers() {

        return teacherService.getAllTeachers();
    }


    // Teacher Login

    @PostMapping("/login")
    public LoginResponse loginTeacher(
            @RequestBody Teacher teacher) {

        Teacher loggedInTeacher =
                teacherService.loginTeacher(
                        teacher.getEmail(),
                        teacher.getPassword()
                );


        return new LoginResponse(
                "Login successful",
                "TEACHER",
                loggedInTeacher.getId(),
                loggedInTeacher.getName()
        );
    }
}