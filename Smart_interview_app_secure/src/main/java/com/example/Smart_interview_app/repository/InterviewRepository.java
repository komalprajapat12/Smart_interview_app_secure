package com.example.Smart_interview_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Smart_interview_app.entity.Interview;

public interface InterviewRepository
extends JpaRepository<Interview,Integer>{

List<Interview> findByCandidateEmail(String email);
  
}