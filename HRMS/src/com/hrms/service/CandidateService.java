package com.hrms.service;

import com.hrms.dto.CandidateHistoryDto;
import com.hrms.dto.CandidateRequestDto;
import com.hrms.dto.CandidateResponseDto;
import com.hrms.dto.InterviewResponseDto;
import com.hrms.entity.Candidate;
import com.hrms.entity.InterviewRound;
import com.hrms.repository.CandidateRepository;
import com.hrms.repository.InterviewRoundRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final InterviewRoundRepository interviewRoundRepository;

    public CandidateService(CandidateRepository candidateRepository, InterviewRoundRepository interviewRoundRepository) {
        this.candidateRepository = candidateRepository;
        this.interviewRoundRepository = interviewRoundRepository;
    }

    @Transactional
    public CandidateResponseDto createCandidate(CandidateRequestDto dto, String createdBy) {
        if (dto.getEmail() != null && candidateRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Candidate with email " + dto.getEmail() + " already exists");
        }

        Candidate candidate = new Candidate();
        candidate.setName(dto.getName());
        candidate.setEmail(dto.getEmail());
        candidate.setPhone(dto.getPhone());
        candidate.setExperienceYears(dto.getExperienceYears());
        candidate.setCurrentCompany(dto.getCurrentCompany());
        candidate.setCurrentCtc(dto.getCurrentCtc());
        candidate.setExpectedCtc(dto.getExpectedCtc());
        candidate.setNoticePeriod(dto.getNoticePeriod());
        candidate.setResumeUrl(dto.getResumeUrl());
        candidate.setOverallStatus("APPLIED");
        candidate.setCurrentStage("APPLICATION_RECEIVED");
        candidate.setCreatedBy(createdBy != null ? createdBy : "HR_RECRUITER");

        Candidate saved = candidateRepository.save(candidate);
        return CandidateResponseDto.fromEntity(saved);
    }

    public List<CandidateResponseDto> getAllCandidates(String status) {
        List<Candidate> candidates;
        if (status != null && !status.trim().isEmpty()) {
            candidates = candidateRepository.findByOverallStatus(status.trim().toUpperCase());
        } else {
            candidates = candidateRepository.findAll();
        }
        return candidates.stream()
                .map(CandidateResponseDto::fromEntity)
                .collect(Collectors.toList());
    }

    public Candidate getCandidateEntity(UUID id) {
        return candidateRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Candidate not found with id: " + id));
    }

    public CandidateResponseDto getCandidateById(UUID id) {
        Candidate candidate = getCandidateEntity(id);
        return CandidateResponseDto.fromEntity(candidate);
    }

    @Transactional
    public CandidateResponseDto updateCandidate(UUID id, CandidateRequestDto dto) {
        Candidate existing = getCandidateEntity(id);

        if (dto.getEmail() != null && !dto.getEmail().equalsIgnoreCase(existing.getEmail())) {
            if (candidateRepository.existsByEmail(dto.getEmail())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email " + dto.getEmail() + " is already in use");
            }
            existing.setEmail(dto.getEmail());
        }

        if (dto.getName() != null) existing.setName(dto.getName());
        if (dto.getPhone() != null) existing.setPhone(dto.getPhone());
        if (dto.getExperienceYears() != null) existing.setExperienceYears(dto.getExperienceYears());
        if (dto.getCurrentCompany() != null) existing.setCurrentCompany(dto.getCurrentCompany());
        if (dto.getCurrentCtc() != null) existing.setCurrentCtc(dto.getCurrentCtc());
        if (dto.getExpectedCtc() != null) existing.setExpectedCtc(dto.getExpectedCtc());
        if (dto.getNoticePeriod() != null) existing.setNoticePeriod(dto.getNoticePeriod());
        if (dto.getResumeUrl() != null) existing.setResumeUrl(dto.getResumeUrl());

        Candidate updated = candidateRepository.save(existing);
        return CandidateResponseDto.fromEntity(updated);
    }

    public CandidateHistoryDto getCandidateHistory(UUID id) {
        Candidate candidate = getCandidateEntity(id);
        List<InterviewRound> rounds = interviewRoundRepository.findByCandidateIdOrderByScheduledDateAsc(id);
        List<InterviewResponseDto> roundDtos = rounds.stream()
                .map(InterviewResponseDto::fromEntity)
                .collect(Collectors.toList());

        return new CandidateHistoryDto(CandidateResponseDto.fromEntity(candidate), roundDtos);
    }

    public CandidateHistoryDto trackCandidateByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email address is required to track status");
        }
        Candidate candidate = candidateRepository.findByEmailIgnoreCase(email.trim())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No candidate application found with email: " + email.trim()));

        List<InterviewRound> rounds = interviewRoundRepository.findByCandidateIdOrderByScheduledDateAsc(candidate.getId());
        List<InterviewResponseDto> roundDtos = rounds.stream()
                .map(InterviewResponseDto::fromEntity)
                .collect(Collectors.toList());

        return new CandidateHistoryDto(CandidateResponseDto.fromEntity(candidate), roundDtos);
    }
}
