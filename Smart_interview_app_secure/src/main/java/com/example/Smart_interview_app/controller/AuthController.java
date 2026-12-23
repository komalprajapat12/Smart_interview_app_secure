package com.example.Smart_interview_app.controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import com.example.Smart_interview_app.entity.Candidate;
import com.example.Smart_interview_app.service.CandidateService;

import jakarta.servlet.http.HttpSession;

/*
 * Login itself (POST /login) is handled by Spring Security,
 * see security/SecurityConfig and security/AppAuthenticationProvider.
 */
@Controller
public class AuthController {

    private final CandidateService candidateService;

    public AuthController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    // only these form fields may be bound (blocks setting id/role from the form)
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.setAllowedFields("name", "email", "password", "phone", "qualification");
    }

    // Home page = login page
    @GetMapping({"/", "/login"})
    public String home() {
        return "login";
    }

    // Open registration page
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("candidate", new Candidate());
        return "register";
    }

    // Save candidate (password is hashed inside the service)
    @PostMapping("/registerCandidate")
    public String registerCandidate(@ModelAttribute Candidate candidate, Model model) {

        try {
            candidateService.registerCandidate(candidate);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }

        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();
        SecurityContextHolder.clearContext();

        return "redirect:/";
    }
}
