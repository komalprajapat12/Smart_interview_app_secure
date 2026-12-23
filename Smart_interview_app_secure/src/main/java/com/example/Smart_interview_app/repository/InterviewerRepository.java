package com.example.Smart_interview_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Smart_interview_app.entity.Interviewer;

public interface InterviewerRepository 
        extends JpaRepository<Interviewer, Long> {

    Interviewer findByEmail(String email);

    Interviewer findByEmployeeId(String employeeId);
}
