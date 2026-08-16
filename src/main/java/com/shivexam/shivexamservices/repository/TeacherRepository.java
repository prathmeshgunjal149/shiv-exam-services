package com.shivexam.shivexamservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shivexam.shivexamservices.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    boolean existsByEmail(String email);

    Teacher findByEmail(String email);
}