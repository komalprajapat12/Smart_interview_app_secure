package com.example.Smart_interview_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Smart_interview_app.entity.Candidate;

public interface CandidateRepository
extends JpaRepository<Candidate,Integer>{

Candidate findByEmail(String email);

}