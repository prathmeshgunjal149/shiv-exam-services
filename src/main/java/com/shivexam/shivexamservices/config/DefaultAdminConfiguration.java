package com.shivexam.shivexamservices.config;

import com.shivexam.shivexamservices.entity.Admin;
import com.shivexam.shivexamservices.repository.AdminRepository;
import com.shivexam.shivexamservices.entity.Student;
import com.shivexam.shivexamservices.entity.Teacher;
import com.shivexam.shivexamservices.repository.StudentRepository;
import com.shivexam.shivexamservices.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DefaultAdminConfiguration {
    @Bean
    CommandLineRunner createDefaultAccounts(AdminRepository repository, StudentRepository students,
            TeacherRepository teachers, PasswordEncoder encoder,
            @Value("${shivexam.admin.email}") String email,
            @Value("${shivexam.admin.password}") String password) {
        return args -> {
            if (repository.findByEmail(email) == null) {
                Admin admin = new Admin();
                admin.setName("ShivExam Administrator");
                admin.setEmail(email);
                admin.setPassword(encoder.encode(password));
                repository.save(admin);
            }
            if (students.findByEmail("student@shivexam.com") == null) {
                Student student = new Student();
                student.setName("Demo Student"); student.setEmail("student@shivexam.com");
                student.setMobile("9000000001"); student.setPassword(encoder.encode("Student@123"));
                students.save(student);
            }
            if (teachers.findByEmail("teacher@shivexam.com") == null) {
                Teacher teacher = new Teacher();
                teacher.setName("Demo Teacher"); teacher.setEmail("teacher@shivexam.com");
                teacher.setMobile("9000000002"); teacher.setPassword(encoder.encode("Teacher@123"));
                teachers.save(teacher);
            }
        };
    }
}
