# HRMS — Recruitment & Multi-Round Interview Management System

A full-stack Human Resource Management System (HRMS) module built with Java 17, Spring Boot 3, PostgreSQL, Spring Data JPA, and Keycloak integration to streamline enterprise hiring from candidate application through multi-round technical and HR evaluations.

## Key Features
- **Candidate Management:** Add, update, filter (`ACTIVE`, `IN_PROGRESS`), and track candidates with unique email validation.
- **3-Round Interview Pipeline:** Schedule and evaluate multi-round interviews (`R1`, `R2`, `HR Round`) with meeting links, ratings, and feedback remarks.
- **Automated Stage Progression:** Automatically advances candidates on passing rounds or marks them `REJECTED` / `SELECTED` based on evaluation results.
- **Keycloak Interviewer Integration:** Fetches available interviewers via `EmployeeService` for structured assignment.
- **Dual Web Portals:**
  - **HR Recruiter Dashboard (`index.html`):** Manage candidates, schedule interview rounds, submit results, and view full interview timelines.
  - **Public Candidate Portal (`apply.html`):** Allow applicants to submit applications and track their live interview status by email.

## Tech Stack
- **Backend:** Java 17, Spring Boot 3.2.4 (Web, Data JPA, Security, OAuth2 Resource Server)
- **Database:** PostgreSQL (`candidates` & `interview_rounds` relational schema)
- **Frontend:** HTML5, CSS3, JavaScript (`fetch` API)
- **IAM:** Keycloak OIDC / JWT

## REST API Endpoints
- **Candidates (`/api/v1/candidates`):** `POST`, `GET`, `GET /{id}`, `PUT /{id}`, `GET /{id}/history`, `GET /track?email=...`
- **Interviews (`/api/v1/interviews`):** `GET`, `POST`, `GET /candidate/{candidateId}`, `PATCH /{id}/result`, `PUT /{id}/result`
- **Employees (`/api/v1/employees`):** `GET /interviewers`

## Local Setup
1. Create a PostgreSQL database named `hrms_recruitment`.
2. Update your PostgreSQL username and password in `HRMS/src/application.properties` (or set the `DB_PASSWORD` environment variable).
3. Run `HrmsApplication.java` (port `8080`) — Hibernate automatically creates the `candidates` and `interview_rounds` tables on startup.
