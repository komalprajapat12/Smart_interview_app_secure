package com.example.Smart_interview_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @GetMapping("/adminDashboard")
    public String adminDashboard(){
      

        return "dashboard";
    }

}