package com.hrms.controller;

import com.hrms.dto.CandidateHistoryDto;
import com.hrms.dto.CandidateRequestDto;
import com.hrms.dto.CandidateResponseDto;
import com.hrms.service.CandidateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    // POST /api/v1/candidates -> Add candidate
    @PostMapping
    public ResponseEntity<CandidateResponseDto> createCandidate(
            @RequestBody CandidateRequestDto candidateDto,
            Authentication authentication) {
        String createdBy = (authentication != null) ? authentication.getName() : "HR_RECRUITER";
        CandidateResponseDto saved = candidateService.createCandidate(candidateDto, createdBy);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // GET /api/v1/candidates -> List all candidates (optional filter: ?status=ACTIVE or ?status=IN_PROGRESS)
    @GetMapping
    public ResponseEntity<List<CandidateResponseDto>> getAllCandidates(
            @RequestParam(name = "status", required = false) String status) {
        List<CandidateResponseDto> candidates = candidateService.getAllCandidates(status);
        return ResponseEntity.ok(candidates);
    }

    // GET /api/v1/candidates/track?email=... -> Public endpoint for candidate to view their interview status & results
    @GetMapping("/track")
    public ResponseEntity<CandidateHistoryDto> trackCandidateByEmail(
            @RequestParam(name = "email") String email) {
        CandidateHistoryDto history = candidateService.trackCandidateByEmail(email);
        return ResponseEntity.ok(history);
    }

    // GET /api/v1/candidates/{id} -> Get single candidate
    @GetMapping("/{id}")
    public ResponseEntity<CandidateResponseDto> getCandidateById(@PathVariable("id") UUID id) {
        CandidateResponseDto candidate = candidateService.getCandidateById(id);
        return ResponseEntity.ok(candidate);
    }

    // PUT /api/v1/candidates/{id} -> Update candidate details
    @PutMapping("/{id}")
    public ResponseEntity<CandidateResponseDto> updateCandidate(
            @PathVariable("id") UUID id,
            @RequestBody CandidateRequestDto candidateDto) {
        CandidateResponseDto updated = candidateService.updateCandidate(id, candidateDto);
        return ResponseEntity.ok(updated);
    }

    // GET /api/v1/candidates/{id}/history -> Complete interview rounds timeline & evaluations
    @GetMapping("/{id}/history")
    public ResponseEntity<CandidateHistoryDto> getCandidateHistory(@PathVariable("id") UUID id) {
        CandidateHistoryDto history = candidateService.getCandidateHistory(id);
        return ResponseEntity.ok(history);
    }
}
