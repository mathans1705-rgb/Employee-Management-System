package com.studentattendance.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentattendance.project.model.LeaveRequest;
import com.studentattendance.project.repository.LeaveRepository;

@Service
public class AdminService {

    @Autowired
    private LeaveRepository leaveRepo;

    public List<LeaveRequest> getPendingLeaves() {
        return leaveRepo.findByStatus("Pending");
    }

    public void approveLeave(int id) {
        LeaveRequest l = leaveRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        l.setStatus("Approved");
        leaveRepo.save(l);
    }

    public void rejectLeave(int id) {
        LeaveRequest l = leaveRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        l.setStatus("Rejected");
        leaveRepo.save(l);
    }

}
