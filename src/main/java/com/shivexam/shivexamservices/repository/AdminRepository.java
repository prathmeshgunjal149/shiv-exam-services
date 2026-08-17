package com.shivexam.shivexamservices.repository;

import com.shivexam.shivexamservices.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    Admin findByEmail(String email);
}
