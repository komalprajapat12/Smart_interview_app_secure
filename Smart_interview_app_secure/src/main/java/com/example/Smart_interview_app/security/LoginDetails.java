package com.example.Smart_interview_app.security;

/** Extra values sent by the login form besides email and password. */
public record LoginDetails(String role, String employeeId) {
}
