package com.hrms.service;

import com.hrms.dto.KeycloakUserDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);

    @Value("${keycloak.auth-server-url:}")
    private String keycloakServerUrl;

    @Value("${keycloak.realm:hrms}")
    private String realm;


    private static final List<KeycloakUserDto> SEEDED_EMPLOYEES = List.of(
            new KeycloakUserDto(
                    UUID.fromString("123e4567-e89b-12d3-a456-426614174000"),
                    "vikram.seth",
                    "Vikram",
                    "Seth",
                    "vikram.seth@company.com",
                    List.of("ROLE_INTERVIEWER", "ROLE_TECH_LEAD")
            ),
            new KeycloakUserDto(
                    UUID.fromString("234e5678-e89b-12d3-a456-426614174001"),
                    "priya.nair",
                    "Priya",
                    "Nair",
                    "priya.nair@company.com",
                    List.of("ROLE_INTERVIEWER", "ROLE_SENIOR_DEV")
            ),
            new KeycloakUserDto(
                    UUID.fromString("567e8901-e89b-12d3-a456-426614174004"),
                    "aditya.recruiter",
                    "Aditya",
                    "Singh",
                    "aditya.recruiter@company.com",
                    List.of("ROLE_HR_RECRUITER", "ROLE_ADMIN", "ROLE_INTERVIEWER")
            )
    );

    public List<KeycloakUserDto> getAvailableInterviewers() {
        List<KeycloakUserDto> interviewers = new ArrayList<>();
        for (KeycloakUserDto user : SEEDED_EMPLOYEES) {
            if (user.getRoles().contains("ROLE_INTERVIEWER") || user.getRoles().contains("ROLE_HR_RECRUITER")) {
                interviewers.add(user);
            }
        }
        return interviewers;
    }

    public KeycloakUserDto getEmployeeById(UUID id) {
        return SEEDED_EMPLOYEES.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
