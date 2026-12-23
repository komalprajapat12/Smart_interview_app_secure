package com.example.Smart_interview_app.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Smart_interview_app.entity.Candidate;
import com.example.Smart_interview_app.entity.Interview;
import com.example.Smart_interview_app.service.EmailService;
import com.example.Smart_interview_app.service.InterviewService;
import com.example.Smart_interview_app.service.CandidateService;

@Controller
public class InterviewController {

    @Autowired
    private InterviewService interviewService;

     @Autowired
    private CandidateService candidateService;


    @Autowired
    private EmailService emailService;

    // Open interview scheduling page
    @GetMapping("/scheduleInterview/{id}")
public String scheduleInterview(@PathVariable int id, Model model) {

    Candidate candidate = candidateService.getCandidateById(id);

    Interview interview = new Interview();
    interview.setCandidateName(candidate.getName());
    interview.setCandidateEmail(candidate.getEmail());

    model.addAttribute("interview", interview);

    return "schedule-interview";
}
   
    // Save interview
    @PostMapping("/saveInterview")
    public String saveInterview(@ModelAttribute Interview interview) {

        interviewService.saveInterview(interview);

        // // Send email notification
        // emailService.sendInterviewEmail(
        //         interview.getCandidateEmail(),
        //         interview.getDate(),
        //         interview.getTime(),
        //         interview.getMeetingLink());

        return "redirect:/interviews";
    }
     
@GetMapping("/deleteInterview/{id}")
public String deleteInterview1(@PathVariable int id) {

    interviewService.deleteInterview(id);

    return "redirect:/interviews";
}

    // Interview list
    @GetMapping("/interviews")
    public String interviewList(Model model) {

        List<Interview> list =
                interviewService.getAllInterviews();

        model.addAttribute("interviews", list);

        return "interview-list";
    }

   
   
    @GetMapping("/editInterview/{id}")
public String editInterview(@PathVariable int id, Model model) {

    Interview interview = interviewService.getInterviewById(id);

    model.addAttribute("interview", interview);

    return "edit-interview";
}

 @PostMapping("/updateInterview")
public String updateInterview(@ModelAttribute Interview interview) {

    interviewService.saveInterview(interview);

    return "redirect:/interviews";
}

    @PostMapping("/updateResult")
public String updateResult(
        @RequestParam int id,
        @RequestParam String status) {

    Interview interview = interviewService.getInterviewById(id);

    if (interview == null) {
        return "redirect:/results";
    }

    interview.setStatus(status);
    interviewService.saveInterview(interview);

    return "/dashboard";
}
  @GetMapping("/results")
public String showResults(Model model) {

    model.addAttribute("interviews",
            interviewService.getAllInterviews());

    return "result-list";
}
 

}