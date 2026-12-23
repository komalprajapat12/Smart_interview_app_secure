package com.example.Smart_interview_app.security;

import org.springframework.security.authentication.AuthenticationDetailsSource;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;

/** Copies the "role" and "employeeId" form fields into the login request. */
@Component
public class LoginDetailsSource
        implements AuthenticationDetailsSource<HttpServletRequest, LoginDetails> {

    @Override
    public LoginDetails buildDetails(HttpServletRequest request) {
        return new LoginDetails(
                request.getParameter("role"),
                request.getParameter("employeeId"));
    }
}
