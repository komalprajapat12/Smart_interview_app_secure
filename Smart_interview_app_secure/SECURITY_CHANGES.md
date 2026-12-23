# Security changes (Smart Interview App)

| Problem | Fix |
|---|---|
| Plain-text passwords | BCrypt hashing (`BCryptPasswordEncoder`) in `CandidateService` / `InterviewerService`. Login uses `matches()`. |
| No interviewer ID | New `employeeId` field (unique). Admin login needs email + password + Interviewer ID. |
| Anyone could open `/adminDashboard` | Spring Security: admin URLs need ROLE_ADMIN; `/candidateDashboard`, `/viewResult` need ROLE_USER. |
| No session after login | Spring Security session; logout clears it. |
| `?email=` could be changed to see others' data | Controllers read the email from the logged-in user (`Principal`). |
| Anyone could register an admin | `/saveInterviewer` needs the company invite code (`app.interviewer.invite-code`). |
| Form could set `id` / `role` | `@InitBinder` whitelists form fields. |
| Debug prints of email/role | Removed. |

## Before you run
1. Set the invite code: environment variable `INTERVIEWER_INVITE_CODE` (default `CHANGE-THIS-CODE`).
2. Old candidates with plain-text passwords still log in once and are upgraded to BCrypt automatically.
3. Old interviewers have no Interviewer ID, so register them again (the `employee_id` column is added automatically by `ddl-auto=update`).
4. Passwords must be at least 8 characters.

## Files changed / added
New: `security/` package (SecurityConfig, AppAuthenticationProvider, LoginDetails, LoginDetailsSource), `InterviewerService`.
Changed: `AuthController`, `InterviewerController`, `CandidateController`, `CandidateService`, `Interviewer`, `InterviewerRepository`, `pom.xml`, `application.properties`, templates `login`, `register`, `registerInterviewer`, `candidate-dashboard`.

## Still to improve
- Delete links are GET requests (`/deleteCandidate/{id}`); change them to POST forms.
- Move DB/mail passwords out of `application.properties` into environment variables.
