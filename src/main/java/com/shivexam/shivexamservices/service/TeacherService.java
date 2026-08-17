package com.shivexam.shivexamservices.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.shivexam.shivexamservices.entity.Teacher;
import com.shivexam.shivexamservices.repository.TeacherRepository;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final PasswordEncoder passwordEncoder;

    public TeacherService(TeacherRepository teacherRepository, PasswordEncoder passwordEncoder) {
        this.teacherRepository = teacherRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Teacher createTeacher(Teacher teacher) {

        if (teacherRepository.existsByEmail(teacher.getEmail())) {
            throw new RuntimeException("Teacher email already exists");
        }

        teacher.setPassword(passwordEncoder.encode(teacher.getPassword()));
        return teacherRepository.save(teacher);
    }


    public List<Teacher> getAllTeachers() {

        return teacherRepository.findAll();
    }


    public Teacher getTeacherByEmail(String email) {

        return teacherRepository.findByEmail(email);
    }


    // Teacher Login

    public Teacher loginTeacher(
            String email,
            String password) {

        Teacher teacher =
                teacherRepository.findByEmail(email);


        if (teacher == null) {

            throw new RuntimeException(
                    "Teacher not found"
            );
        }


        if (!passwordEncoder.matches(password, teacher.getPassword())) {

            throw new RuntimeException(
                    "Invalid password"
            );
        }


        return teacher;
    }
}
