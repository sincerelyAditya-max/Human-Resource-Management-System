package com.hrms.controller;

import com.hrms.dto.InterviewResponseDto;
import com.hrms.dto.InterviewResultUpdateDto;
import com.hrms.dto.InterviewScheduleRequestDto;
import com.hrms.service.InterviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/interviews")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    // GET /api/v1/interviews -> View all interviews (see selected and rejected candidates)
    @GetMapping
    public ResponseEntity<List<InterviewResponseDto>> getAllInterviews() {
        List<InterviewResponseDto> list = interviewService.getAllInterviews();
        return ResponseEntity.ok(list);
    }

    // POST /api/v1/interviews -> Schedule an interview round
    @PostMapping
    public ResponseEntity<InterviewResponseDto> scheduleInterview(
            @RequestBody InterviewScheduleRequestDto requestDto) {
        InterviewResponseDto savedRound = interviewService.scheduleInterview(requestDto);
        return new ResponseEntity<>(savedRound, HttpStatus.CREATED);
    }

    // GET /api/v1/interviews/candidate/{candidateId} -> Get history of candidate rounds
    @GetMapping("/candidate/{candidateId}")
    public ResponseEntity<List<InterviewResponseDto>> getCandidateInterviews(
            @PathVariable("candidateId") UUID candidateId) {
        List<InterviewResponseDto> history = interviewService.getInterviewHistory(candidateId);
        return ResponseEntity.ok(history);
    }

    // PATCH /api/v1/interviews/{id}/result -> Update result (Selected / Rejected) and remarks
    @PatchMapping("/{id}/result")
    public ResponseEntity<InterviewResponseDto> updateInterviewResult(
            @PathVariable("id") UUID id,
            @RequestBody InterviewResultUpdateDto details) {
        InterviewResponseDto updatedRound = interviewService.updateInterviewResult(id, details);
        return ResponseEntity.ok(updatedRound);
    }

    @PutMapping("/{id}/result")
    public ResponseEntity<InterviewResponseDto> updateInterviewResultPut(
            @PathVariable("id") UUID id,
            @RequestBody InterviewResultUpdateDto details) {
        return updateInterviewResult(id, details);
    }
}
