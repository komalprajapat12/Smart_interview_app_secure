package com.example.Smart_interview_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import com.example.Smart_interview_app.entity.Interviewer;
import com.example.Smart_interview_app.service.InterviewerService;

@Controller
public class InterviewerController {

    private final InterviewerService interviewerService;

    public InterviewerController(InterviewerService interviewerService) {
        this.interviewerService = interviewerService;
    }

    // only these form fields may be bound (blocks mass-assignment of id/role)
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.setAllowedFields("name", "email", "password", "employeeId");
    }

    /* Open Register Page */
    @GetMapping("/registerInterviewer")
    public String showRegisterPage(Model model) {
        model.addAttribute("interviewer", new Interviewer());
        return "registerInterviewer";
    }

    /* Save Interviewer (needs company invite code) */
    @PostMapping("/saveInterviewer")
    public String saveInterviewer(
            @ModelAttribute Interviewer interviewer,
            @RequestParam String inviteCode,
            Model model) {

        try {
            interviewerService.register(interviewer, inviteCode);
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "registerInterviewer";
        }

        return "redirect:/";
    }
}
