package com.hrms.service;

import com.hrms.dto.InterviewResponseDto;
import com.hrms.dto.InterviewResultUpdateDto;
import com.hrms.dto.InterviewScheduleRequestDto;
import com.hrms.dto.KeycloakUserDto;
import com.hrms.entity.Candidate;
import com.hrms.entity.InterviewRound;
import com.hrms.repository.CandidateRepository;
import com.hrms.repository.InterviewRoundRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class InterviewService {

    private final InterviewRoundRepository interviewRepository;
    private final CandidateRepository candidateRepository;
    private final EmployeeService employeeService;

    public InterviewService(InterviewRoundRepository interviewRepository,
                            CandidateRepository candidateRepository,
                            EmployeeService employeeService) {
        this.interviewRepository = interviewRepository;
        this.candidateRepository = candidateRepository;
        this.employeeService = employeeService;
    }

    @Transactional
    public InterviewResponseDto scheduleInterview(InterviewScheduleRequestDto dto) {
        if (dto.getCandidateId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Candidate ID is required");
        }

        Candidate candidate = candidateRepository.findById(dto.getCandidateId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Candidate not found"));

        if ("REJECTED".equalsIgnoreCase(candidate.getOverallStatus())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot schedule interview for a rejected candidate");
        }

        String interviewerName = dto.getInterviewerName();
        String interviewerEmail = dto.getInterviewerEmail();
        if (dto.getInterviewerId() != null && (interviewerName == null || interviewerName.isBlank())) {
            KeycloakUserDto emp = employeeService.getEmployeeById(dto.getInterviewerId());
            if (emp != null) {
                interviewerName = emp.getFullName();
                interviewerEmail = emp.getEmail();
            }
        }
        if (interviewerName == null || interviewerName.isBlank()) interviewerName = "Interviewer";
        if (interviewerEmail == null || interviewerEmail.isBlank()) interviewerEmail = "interviewer@company.com";

        InterviewRound round = new InterviewRound();
        round.setCandidate(candidate);
        round.setRoundName(dto.getRoundName() != null ? dto.getRoundName() : "R1");
        round.setInterviewerId(dto.getInterviewerId() != null ? dto.getInterviewerId() : UUID.randomUUID());
        round.setInterviewerName(interviewerName);
        round.setInterviewerEmail(interviewerEmail);
        round.setScheduledDate(dto.getScheduledDate());
        round.setScheduledTime(dto.getScheduledTime());
        round.setMode(dto.getMode() != null ? dto.getMode() : "Online (Google Meet)");
        round.setMeetingLink(dto.getMeetingLink());
        round.setStatus("SCHEDULED");
        round.setResult("PENDING");
        round.setScheduledAt(LocalDateTime.now());

        // Update candidate stage
        candidate.setOverallStatus("IN_PROGRESS");
        candidate.setCurrentStage(round.getRoundName() + " Scheduled");
        candidateRepository.save(candidate);

        InterviewRound saved = interviewRepository.save(round);
        return InterviewResponseDto.fromEntity(saved);
    }

    public List<InterviewResponseDto> getAllInterviews() {
        return interviewRepository.findAll().stream()
                .map(InterviewResponseDto::fromEntity)
                .collect(Collectors.toList());
    }

    public List<InterviewResponseDto> getInterviewHistory(UUID candidateId) {
        return interviewRepository.findByCandidateIdOrderByScheduledDateAsc(candidateId).stream()
                .map(InterviewResponseDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Transactional
    public InterviewResponseDto updateInterviewResult(UUID id, InterviewResultUpdateDto details) {
        InterviewRound round = interviewRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Interview round not found"));

        if (details.getResult() == null || details.getResult().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Result is required (SELECTED or REJECTED)");
        }

        String resultUpper = details.getResult().trim().toUpperCase();
        round.setStatus("COMPLETED");
        round.setResult(resultUpper);
        round.setRemarks(details.getRemarks());
        round.setEvaluatedAt(LocalDateTime.now());

        Candidate candidate = round.getCandidate();
        if ("REJECTED".equals(resultUpper)) {
            candidate.setOverallStatus("REJECTED");
            candidate.setCurrentStage("Rejected at " + round.getRoundName());
        } else {
            boolean isFinal = Boolean.TRUE.equals(details.getIsFinalRound())
                    || (round.getRoundName() != null && round.getRoundName().toUpperCase().contains("HR"));

            if (isFinal) {
                candidate.setOverallStatus("SELECTED");
                candidate.setCurrentStage("Selected (All rounds cleared)");
            } else {
                candidate.setOverallStatus("IN_PROGRESS");
                candidate.setCurrentStage("Passed " + round.getRoundName() + " (Ready for next round)");
            }
        }

        candidateRepository.save(candidate);
        InterviewRound updatedRound = interviewRepository.save(round);
        return InterviewResponseDto.fromEntity(updatedRound);
    }
}
