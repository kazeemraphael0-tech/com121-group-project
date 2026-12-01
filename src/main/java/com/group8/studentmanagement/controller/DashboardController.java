
package com.group8.studentmanagement.controller;

import com.group8.studentmanagement.service.StudentService;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final StudentService studentService;

    public DashboardController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/dashboard")
    public String showDashboard(
            @AuthenticationPrincipal UserDetails userDetails,
            Model model) {

        String username = "Administrator";

        if (userDetails != null) {
            username = userDetails.getUsername();
        }

        model.addAttribute("adminName", username);

        String initials = username.length() >= 2
                ? username.substring(0, 2).toUpperCase()
                : username.toUpperCase();

        model.addAttribute("adminInitials", initials);

        model.addAttribute(
                "totalStudents",
                studentService.getTotalStudents()
        );

        return "dashboard";
    }
}
