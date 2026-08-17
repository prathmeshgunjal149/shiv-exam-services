package com.shivexam.shivexamservices.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.shivexam.shivexamservices.dto.LoginRequest;
import com.shivexam.shivexamservices.dto.LoginResponse;
import com.shivexam.shivexamservices.entity.Student;
import com.shivexam.shivexamservices.entity.Teacher;
import com.shivexam.shivexamservices.entity.Admin;
import com.shivexam.shivexamservices.repository.StudentRepository;
import com.shivexam.shivexamservices.repository.TeacherRepository;

@Service
public class AuthService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final PasswordEncoder passwordEncoder;
    private final AdminService adminService;

    public AuthService(
            StudentRepository studentRepository,
            TeacherRepository teacherRepository,
            PasswordEncoder passwordEncoder,
            AdminService adminService) {

        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.passwordEncoder = passwordEncoder;
        this.adminService = adminService;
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

            if (passwordEncoder.matches(request.getPassword(), teacher.getPassword())) {

                return new LoginResponse(
                        "Login successful",
                        "TEACHER",
                        teacher.getId(),
                        teacher.getName()
                );
            }
        }

        // ADMIN LOGIN
        try {
            Admin admin = adminService.login(request.getEmail(), request.getPassword());
            return new LoginResponse("Login successful", "ADMIN", admin.getId(), admin.getName());
        } catch (IllegalArgumentException ignored) {
            // Invalid admin credentials fall through to the common login error.
        }


        // =========================
        // INVALID LOGIN
        // =========================

        throw new RuntimeException(
                "Invalid email or password"
        );
    }
}
