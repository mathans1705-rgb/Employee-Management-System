package com.studentattendance.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.studentattendance.project.model.LeaveRequest;
import com.studentattendance.project.model.Student;
import com.studentattendance.project.service.StudentService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/attendance")
    public String markAttendance(HttpSession session) {
        Student student = (Student) session.getAttribute("student");
        service.markAttendance(student);
        return "redirect:/student/dashboard";
    }


    @GetMapping("/leave")
    public String leaveForm(Model model) {
        model.addAttribute("leave", new LeaveRequest());
        return "apply_leave";
    }
    @PostMapping("/leave")
    public String applyLeave(@ModelAttribute LeaveRequest leave, HttpSession session) {
        Student student = (Student) session.getAttribute("student");

        if (student == null) {
            return "redirect:/login";
        }

        service.applyLeave(leave, student);

        return "redirect:/student/dashboard"; 
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "student_dashboard";
    }


}

