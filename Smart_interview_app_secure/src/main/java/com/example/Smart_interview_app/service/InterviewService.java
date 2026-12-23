package com.example.Smart_interview_app.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Smart_interview_app.entity.Interview;
import com.example.Smart_interview_app.repository.InterviewRepository;

@Service
public class InterviewService {

    @Autowired
    private InterviewRepository interviewRepository;

    // Save interview
    public void saveInterview(Interview interview) {
        interviewRepository.save(interview);
    }

    // Get all interviews
    public List<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }

    // Find interviews by candidate email
    public List<Interview> getInterviewsByEmail(String email) {
        return interviewRepository.findByCandidateEmail(email);
    }

    // Delete interview
    public void deleteInterview(int id) {
        interviewRepository.deleteById(id);
    }

    // public Interview getLatestInterviewByEmail(String email) {
        
    //     throw new UnsupportedOperationException("Unimplemented method 'getLatestInterviewByEmail'");
    // }

    // public Interview getInterviewById(int id) {
       
    //     throw new UnsupportedOperationException("Unimplemented method 'getInterviewById'");
    // }
    

    public Interview getInterviewById(int id) {
    return interviewRepository.findById(id).orElse(null);
}

 public Interview getLatestInterviewByEmail(String email) {
    List<Interview> list =
            interviewRepository.findByCandidateEmail(email);

    if (list.isEmpty()) return null;

    return list.get(list.size() - 1); // latest
}
}