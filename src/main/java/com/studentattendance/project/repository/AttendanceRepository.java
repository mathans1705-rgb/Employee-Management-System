package com.studentattendance.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentattendance.project.model.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Integer> {
    List<Attendance> findByStudentId(int id);
}

