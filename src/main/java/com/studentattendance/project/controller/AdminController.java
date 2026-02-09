package com.studentattendance.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.studentattendance.project.service.AdminService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/leaves")
    public String viewLeaves(Model model) {
        model.addAttribute("leaves", adminService.getPendingLeaves());
        return "view_leaves";
    }

    @GetMapping("/approve/{id}")
    public String approve(@PathVariable int id) {
        adminService.approveLeave(id);
        return "redirect:/admin/leaves";
    }

    @GetMapping("/reject/{id}")
    public String reject(@PathVariable int id) {
        adminService.rejectLeave(id);
        return "redirect:/admin/leaves";
    }
}
