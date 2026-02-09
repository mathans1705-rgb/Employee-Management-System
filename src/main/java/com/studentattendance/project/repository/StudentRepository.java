package com.studentattendance.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentattendance.project.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    Student findByEmail(String email);
}
