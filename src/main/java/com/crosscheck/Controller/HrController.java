package com.crosscheck.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/hr")
@PreAuthorize("hasRole('HR')")
public class HrController {

    // ==========================================
    // HR Dashboard
    // ==========================================
    @GetMapping("/dashboard")
    public String dashboard() {
        return "Welcome HR";
    }

    // ==========================================
    // HR Profile
    // ==========================================
    @GetMapping("/profile")
    public String profile() {
        return "HR Profile";
    }

    // ==========================================
    // HR Reports
    // ==========================================
    @GetMapping("/reports")
    public String reports() {
        return "HR Reports";
    }
}