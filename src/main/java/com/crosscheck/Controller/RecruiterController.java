package com.crosscheck.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/recruiter")
@PreAuthorize("hasRole('RECRUITER')")
public class RecruiterController {

    // ==========================================
    // Recruiter Dashboard
    // ==========================================
    @GetMapping("/dashboard")
    public String dashboard() {
        return "Welcome Recruiter";
    }

    // ==========================================
    // Recruiter Profile
    // ==========================================
    @GetMapping("/profile")
    public String profile() {
        return "Recruiter Profile";
    }

    // ==========================================
    // Recruiter Candidates
    // ==========================================
    @GetMapping("/candidates")
    public String candidates() {
        return "Recruiter Candidates";
    }
}