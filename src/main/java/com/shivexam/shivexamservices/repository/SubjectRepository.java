package com.shivexam.shivexamservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shivexam.shivexamservices.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

}