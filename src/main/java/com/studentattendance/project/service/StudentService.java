package com.studentattendance.project.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentattendance.project.model.Attendance;
import com.studentattendance.project.model.LeaveRequest;
import com.studentattendance.project.model.Student;
import com.studentattendance.project.repository.AttendanceRepository;
import com.studentattendance.project.repository.LeaveRepository;

@Service
public class StudentService {

    @Autowired
    private AttendanceRepository attendanceRepo;

    @Autowired
    private LeaveRepository leaveRepo;

    public void markAttendance(Student student) {
        Attendance a = new Attendance();
        a.setStudent(student);
        a.setDate(LocalDate.now());
        a.setStatus("Present");
        attendanceRepo.save(a);
    }

    public void applyLeave(LeaveRequest leave, Student student) {
        leave.setStudent(student);
        leave.setStatus("Pending");
        leaveRepo.save(leave);
    }
}

