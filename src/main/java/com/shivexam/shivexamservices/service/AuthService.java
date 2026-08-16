package com.shivexam.shivexamservices.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.shivexam.shivexamservices.dto.LoginRequest;
import com.shivexam.shivexamservices.dto.LoginResponse;
import com.shivexam.shivexamservices.entity.Student;
import com.shivexam.shivexamservices.entity.Teacher;
import com.shivexam.shivexamservices.repository.StudentRepository;
import com.shivexam.shivexamservices.repository.TeacherRepository;

@Service
public class AuthService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            StudentRepository studentRepository,
            TeacherRepository teacherRepository,
            PasswordEncoder passwordEncoder) {

        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public LoginResponse login(LoginRequest request) {

        // =========================
        // STUDENT LOGIN
        // =========================

        Student student =
                studentRepository.findByEmail(request.getEmail());

        if (student != null) {

            boolean passwordMatch =
                    passwordEncoder.matches(
                            request.getPassword(),
                            student.getPassword()
                    );

            if (passwordMatch) {

                return new LoginResponse(
                        "Login successful",
                        "STUDENT",
                        student.getId(),
                        student.getName()
                );
            }
        }


        // =========================
        // TEACHER LOGIN
        // =========================

        Teacher teacher =
                teacherRepository.findByEmail(request.getEmail());

        if (teacher != null) {

            if (teacher.getPassword()
                    .equals(request.getPassword())) {

                return new LoginResponse(
                        "Login successful",
                        "TEACHER",
                        teacher.getId(),
                        teacher.getName()
                );
            }
        }


        // =========================
        // INVALID LOGIN
        // =========================

        throw new RuntimeException(
                "Invalid email or password"
        );
    }
}