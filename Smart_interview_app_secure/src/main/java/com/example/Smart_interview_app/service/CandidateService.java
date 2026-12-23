package com.example.Smart_interview_app.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Smart_interview_app.entity.Candidate;
import com.example.Smart_interview_app.repository.CandidateRepository;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final PasswordEncoder passwordEncoder;

    // constructor injection
    public CandidateService(CandidateRepository candidateRepository,
                            PasswordEncoder passwordEncoder) {
        this.candidateRepository = candidateRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register a new candidate: validate, force role, hash password, save
    public void registerCandidate(Candidate candidate) {

        if (candidate.getEmail() == null || candidate.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required.");
        }
        if (candidate.getPassword() == null || candidate.getPassword().length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters.");
        }
        if (candidateRepository.findByEmail(candidate.getEmail()) != null) {
            throw new IllegalArgumentException("This email is already registered.");
        }

        candidate.setRole("USER");
        candidate.setPassword(passwordEncoder.encode(candidate.getPassword()));
        candidateRepository.save(candidate);
    }

    // Get all candidates
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    // Get candidate by ID
    public Candidate getCandidateById(int id) {
        return candidateRepository.findById(id).orElse(null);
    }

    // Delete candidate
    public void deleteCandidate(int id) {
        candidateRepository.deleteById(id);
    }
}
