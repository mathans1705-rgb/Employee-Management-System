package com.studentattendance.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentattendance.project.model.LeaveRequest;

public interface LeaveRepository extends JpaRepository<LeaveRequest, Integer> {
    List<LeaveRequest> findByStatus(String status);
}

