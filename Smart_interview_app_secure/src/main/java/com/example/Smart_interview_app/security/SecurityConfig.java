package com.example.Smart_interview_app.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /** BCrypt = salted, slow, one-way hash. */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
                                           AppAuthenticationProvider provider,
                                           LoginDetailsSource detailsSource)
            throws Exception {

        http
            .authenticationProvider(provider)

            .authorizeHttpRequests(auth -> auth
                // public pages
                .requestMatchers("/", "/login", "/register", "/registerCandidate",
                        "/registerInterviewer", "/saveInterviewer", "/logout", "/error",
                        "/css/**", "/image/**", "/js/**").permitAll()
                // candidate-only pages
                .requestMatchers("/candidateDashboard", "/viewResult").hasRole("USER")
                // everything else (dashboard, candidates, interviews, results) = admin only
                .anyRequest().hasRole("ADMIN"))

            .formLogin(form -> form
                .loginPage("/")
                .loginProcessingUrl("/login")
                .usernameParameter("email")
                .passwordParameter("password")
                .authenticationDetailsSource(detailsSource)
                .successHandler((request, response, authentication) -> {
                    boolean admin = authentication.getAuthorities().stream()
                            .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
                    response.sendRedirect(request.getContextPath()
                            + (admin ? "/adminDashboard" : "/candidateDashboard"));
                })
                .failureUrl("/?error")
                .permitAll());

        return http.build();
    }
}
