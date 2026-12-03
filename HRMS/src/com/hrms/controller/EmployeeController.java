package com.hrms.controller;

import com.hrms.dto.KeycloakUserDto;
import com.hrms.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // GET /api/v1/employees/interviewers -> Returns available employees from Keycloak
    @GetMapping("/interviewers")
    public ResponseEntity<List<KeycloakUserDto>> getInterviewers() {
        List<KeycloakUserDto> interviewers = employeeService.getAvailableInterviewers();
        return ResponseEntity.ok(interviewers);
    }
}
