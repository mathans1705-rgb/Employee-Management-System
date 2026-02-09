package com.studentattendance.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.studentattendance.project.model.Student;
import com.studentattendance.project.repository.StudentRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private StudentRepository studentRepo;

    @GetMapping("/")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(String email, String password, HttpSession session, Model model) {

        Student s = studentRepo.findByEmail(email);

        if (s != null && s.getPassword().equals(password)) {

           
            session.setAttribute("student", s);

            if (s.getRole().equals("ADMIN"))
                return "admin_dashboard";

            return "student_dashboard";
        }

        model.addAttribute("error", "Invalid Login");
        return "login";
    }
}
