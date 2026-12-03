package com.hrms.dto;

import java.util.ArrayList;
import java.util.List;

public class CandidateHistoryDto {
    private CandidateResponseDto candidate;
    private List<InterviewResponseDto> rounds = new ArrayList<>();

    public CandidateHistoryDto() {}

    public CandidateHistoryDto(CandidateResponseDto candidate, List<InterviewResponseDto> rounds) {
        this.candidate = candidate;
        this.rounds = rounds;
    }

    public CandidateResponseDto getCandidate() {
        return candidate;
    }

    public void setCandidate(CandidateResponseDto candidate) {
        this.candidate = candidate;
    }

    public List<InterviewResponseDto> getRounds() {
        return rounds;
    }

    public void setRounds(List<InterviewResponseDto> rounds) {
        this.rounds = rounds;
    }
}
