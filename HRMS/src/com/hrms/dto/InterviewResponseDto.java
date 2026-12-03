package com.hrms.dto;

import com.hrms.entity.InterviewRound;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

public class InterviewResponseDto {
    private UUID id;
    private UUID candidateId;
    private String candidateName;
    private Integer roundNumber;
    private String roundName;
    private UUID interviewerId;
    private String interviewerName;
    private String interviewerEmail;
    private LocalDate scheduledDate;
    private LocalTime scheduledTime;
    private String mode;
    private String meetingLink;
    private String status;
    private String result;
    private String remarks;
    private Integer rating;
    private LocalDateTime scheduledAt;
    private LocalDateTime evaluatedAt;

    public InterviewResponseDto() {}

    public static InterviewResponseDto fromEntity(InterviewRound round) {
        if (round == null) return null;
        InterviewResponseDto dto = new InterviewResponseDto();
        dto.setId(round.getId());
        if (round.getCandidate() != null) {
            dto.setCandidateId(round.getCandidate().getId());
            dto.setCandidateName(round.getCandidate().getName());
        }
        dto.setRoundNumber(round.getRoundNumber());
        dto.setRoundName(round.getRoundName());
        dto.setInterviewerId(round.getInterviewerId());
        dto.setInterviewerName(round.getInterviewerName());
        dto.setInterviewerEmail(round.getInterviewerEmail());
        dto.setScheduledDate(round.getScheduledDate());
        dto.setScheduledTime(round.getScheduledTime());
        dto.setMode(round.getMode());
        dto.setMeetingLink(round.getMeetingLink());
        dto.setStatus(round.getStatus());
        dto.setResult(round.getResult());
        dto.setRemarks(round.getRemarks());
        dto.setRating(round.getRating());
        dto.setScheduledAt(round.getScheduledAt());
        dto.setEvaluatedAt(round.getEvaluatedAt());
        return dto;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(UUID candidateId) {
        this.candidateId = candidateId;
    }

    public String getCandidateName() {
        return candidateName;
    }

    public void setCandidateName(String candidateName) {
        this.candidateName = candidateName;
    }

    public Integer getRoundNumber() {
        return roundNumber;
    }

    public void setRoundNumber(Integer roundNumber) {
        this.roundNumber = roundNumber;
    }

    public String getRoundName() {
        return roundName;
    }

    public void setRoundName(String roundName) {
        this.roundName = roundName;
    }

    public UUID getInterviewerId() {
        return interviewerId;
    }

    public void setInterviewerId(UUID interviewerId) {
        this.interviewerId = interviewerId;
    }

    public String getInterviewerName() {
        return interviewerName;
    }

    public void setInterviewerName(String interviewerName) {
        this.interviewerName = interviewerName;
    }

    public String getInterviewerEmail() {
        return interviewerEmail;
    }

    public void setInterviewerEmail(String interviewerEmail) {
        this.interviewerEmail = interviewerEmail;
    }

    public LocalDate getScheduledDate() {
        return scheduledDate;
    }

    public void setScheduledDate(LocalDate scheduledDate) {
        this.scheduledDate = scheduledDate;
    }

    public LocalTime getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(LocalTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getMeetingLink() {
        return meetingLink;
    }

    public void setMeetingLink(String meetingLink) {
        this.meetingLink = meetingLink;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public LocalDateTime getScheduledAt() {
        return scheduledAt;
    }

    public void setScheduledAt(LocalDateTime scheduledAt) {
        this.scheduledAt = scheduledAt;
    }

    public LocalDateTime getEvaluatedAt() {
        return evaluatedAt;
    }

    public void setEvaluatedAt(LocalDateTime evaluatedAt) {
        this.evaluatedAt = evaluatedAt;
    }
}
