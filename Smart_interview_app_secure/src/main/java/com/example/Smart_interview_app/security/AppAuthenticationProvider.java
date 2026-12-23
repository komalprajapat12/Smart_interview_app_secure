package com.example.Smart_interview_app.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.List;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.Smart_interview_app.entity.Candidate;
import com.example.Smart_interview_app.entity.Interviewer;
import com.example.Smart_interview_app.repository.CandidateRepository;
import com.example.Smart_interview_app.repository.InterviewerRepository;

/**
 * Checks the login form against MySQL.
 *  - Role ADMIN: email + password (BCrypt) + interviewer/employee ID must all match.
 *  - Role USER : email + password (BCrypt) must match a candidate.
 */
@Component
public class AppAuthenticationProvider implements AuthenticationProvider {

    private final CandidateRepository candidateRepository;
    private final InterviewerRepository interviewerRepository;
    private final PasswordEncoder passwordEncoder;

    public AppAuthenticationProvider(CandidateRepository candidateRepository,
                                     InterviewerRepository interviewerRepository,
                                     PasswordEncoder passwordEncoder) {
        this.candidateRepository = candidateRepository;
        this.interviewerRepository = interviewerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Authentication authenticate(Authentication authentication)
            throws AuthenticationException {

        String email = authentication.getName();
        String rawPassword = authentication.getCredentials() == null
                ? "" : authentication.getCredentials().toString();

        String role = "USER";
        String employeeId = "";
        if (authentication.getDetails() instanceof LoginDetails details) {
            if ("ADMIN".equals(details.role())) {
                role = "ADMIN";
            }
            if (details.employeeId() != null) {
                employeeId = details.employeeId().trim();
            }
        }

        if ("ADMIN".equals(role)) {
            return authenticateAdmin(email, rawPassword, employeeId);
        }
        return authenticateCandidate(email, rawPassword);
    }

    private Authentication authenticateAdmin(String email, String rawPassword,
                                             String employeeId) {

        Interviewer interviewer = interviewerRepository.findByEmail(email);

        boolean ok = interviewer != null
                && interviewer.getEmployeeId() != null
                && interviewer.getEmployeeId().equalsIgnoreCase(employeeId)
                && interviewer.getPassword() != null
                && passwordEncoder.matches(rawPassword, interviewer.getPassword());

        if (!ok) {
            throw new BadCredentialsException("Invalid admin login");
        }
        return success(email, "ROLE_ADMIN");
    }

    private Authentication authenticateCandidate(String email, String rawPassword) {

        Candidate candidate = candidateRepository.findByEmail(email);

        if (candidate == null || candidate.getPassword() == null) {
            throw new BadCredentialsException("Invalid user login");
        }

        String stored = candidate.getPassword();
        boolean ok;

        if (stored.startsWith("$2")) {
            // normal case: BCrypt hash
            ok = passwordEncoder.matches(rawPassword, stored);
        } else {
            // old plain-text row from before this fix: accept once, then upgrade to BCrypt
            ok = MessageDigest.isEqual(
                    rawPassword.getBytes(StandardCharsets.UTF_8),
                    stored.getBytes(StandardCharsets.UTF_8));
            if (ok) {
                candidate.setPassword(passwordEncoder.encode(rawPassword));
                candidateRepository.save(candidate);
            }
        }

        if (!ok) {
            throw new BadCredentialsException("Invalid user login");
        }
        return success(email, "ROLE_USER");
    }

    private Authentication success(String email, String authority) {
        return new UsernamePasswordAuthenticationToken(
                email, null, List.of(new SimpleGrantedAuthority(authority)));
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
