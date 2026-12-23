package com.example.Smart_interview_app.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Smart_interview_app.entity.Interviewer;
import com.example.Smart_interview_app.repository.InterviewerRepository;

@Service
public class InterviewerService {

    private final InterviewerRepository interviewerRepository;
    private final PasswordEncoder passwordEncoder;
    private final String inviteCode;

    public InterviewerService(InterviewerRepository interviewerRepository,
                              PasswordEncoder passwordEncoder,
                              @Value("${app.interviewer.invite-code}") String inviteCode) {
        this.interviewerRepository = interviewerRepository;
        this.passwordEncoder = passwordEncoder;
        this.inviteCode = inviteCode;
    }

    public void register(Interviewer interviewer, String enteredInviteCode) {

        // only company staff who know the invite code can create an admin account
        if (enteredInviteCode == null || !MessageDigest.isEqual(
                enteredInviteCode.getBytes(StandardCharsets.UTF_8),
                inviteCode.getBytes(StandardCharsets.UTF_8))) {
            throw new IllegalArgumentException("Invalid company invite code.");
        }
        if (interviewer.getEmployeeId() == null || interviewer.getEmployeeId().isBlank()) {
            throw new IllegalArgumentException("Interviewer ID is required.");
        }
        if (interviewer.getEmail() == null || interviewer.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required.");
        }
        if (interviewer.getPassword() == null || interviewer.getPassword().length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters.");
        }
        if (interviewerRepository.findByEmail(interviewer.getEmail()) != null
                || interviewerRepository.findByEmployeeId(interviewer.getEmployeeId().trim()) != null) {
            throw new IllegalArgumentException("Email or Interviewer ID is already registered.");
        }

        interviewer.setEmployeeId(interviewer.getEmployeeId().trim());
        interviewer.setPassword(passwordEncoder.encode(interviewer.getPassword()));
        interviewerRepository.save(interviewer);
    }
}
