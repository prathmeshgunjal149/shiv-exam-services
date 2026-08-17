package com.shivexam.shivexamservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shivexam.shivexamservices.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> 
{

    boolean existsByEmail(String email);

    Student findByEmail(String email);
}
