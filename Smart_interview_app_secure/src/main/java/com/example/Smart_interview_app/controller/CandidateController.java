package com.example.Smart_interview_app.controller;


import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Smart_interview_app.entity.Candidate;
import com.example.Smart_interview_app.entity.Interview;
import com.example.Smart_interview_app.service.CandidateService;
import com.example.Smart_interview_app.service.InterviewService;

@Controller
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @Autowired
    private InterviewService interviewService;

    // View all candidates
    @GetMapping("/candidates")
    public String listCandidates(Model model) {

        List<Candidate> list =
                candidateService.getAllCandidates();

        model.addAttribute("candidates", list);

        return "candidate-list";
    }

    // Delete candidate
    @GetMapping("/deleteCandidate/{id}")
    public String deleteCandidate(@PathVariable int id) {

        candidateService.deleteCandidate(id);

        return "redirect:/candidates";
    }

    // Candidate dashboard
    @GetMapping("/candidateDashboard")
    public String dashboard(
            Principal principal,
            Model model) {

        String email = principal.getName();

        List<Interview> interviews =
                interviewService.getInterviewsByEmail(email);

        model.addAttribute("interviews", interviews);

        return "candidate-dashboard";
    }
     @GetMapping("/viewResult")
public String viewResult(
        Principal principal) {

    String email = principal.getName();

    Interview interview =
            interviewService.getLatestInterviewByEmail(email);

    if (interview == null) {
        return "no-result";
    }

    if (interview.getStatus().equals("Selected")) {
        return "selected";
    } else if (interview.getStatus().equals("Rejected")) {
        return "rejected";
    } else {
        return "pending";
    }
}
}