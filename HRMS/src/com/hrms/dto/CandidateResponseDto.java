package com.hrms.dto;

import com.hrms.entity.Candidate;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class CandidateResponseDto {
    private UUID id;
    private String name;
    private String email;
    private String phone;
    private BigDecimal experienceYears;
    private String currentCompany;
    private BigDecimal currentCtc;
    private BigDecimal expectedCtc;
    private Integer noticePeriod;
    private String resumeUrl;
    private String overallStatus;
    private String currentStage;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public CandidateResponseDto() {}

    public static CandidateResponseDto fromEntity(Candidate c) {
        if (c == null) return null;
        CandidateResponseDto dto = new CandidateResponseDto();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setEmail(c.getEmail());
        dto.setPhone(c.getPhone());
        dto.setExperienceYears(c.getExperienceYears());
        dto.setCurrentCompany(c.getCurrentCompany());
        dto.setCurrentCtc(c.getCurrentCtc());
        dto.setExpectedCtc(c.getExpectedCtc());
        dto.setNoticePeriod(c.getNoticePeriod());
        dto.setResumeUrl(c.getResumeUrl());
        dto.setOverallStatus(c.getOverallStatus());
        dto.setCurrentStage(c.getCurrentStage());
        dto.setCreatedAt(c.getCreatedAt());
        dto.setUpdatedAt(c.getUpdatedAt());
        return dto;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public BigDecimal getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(BigDecimal experienceYears) {
        this.experienceYears = experienceYears;
    }

    public String getCurrentCompany() {
        return currentCompany;
    }

    public void setCurrentCompany(String currentCompany) {
        this.currentCompany = currentCompany;
    }

    public BigDecimal getCurrentCtc() {
        return currentCtc;
    }

    public void setCurrentCtc(BigDecimal currentCtc) {
        this.currentCtc = currentCtc;
    }

    public BigDecimal getExpectedCtc() {
        return expectedCtc;
    }

    public void setExpectedCtc(BigDecimal expectedCtc) {
        this.expectedCtc = expectedCtc;
    }

    public Integer getNoticePeriod() {
        return noticePeriod;
    }

    public void setNoticePeriod(Integer noticePeriod) {
        this.noticePeriod = noticePeriod;
    }

    public String getResumeUrl() {
        return resumeUrl;
    }

    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }

    public String getOverallStatus() {
        return overallStatus;
    }

    public void setOverallStatus(String overallStatus) {
        this.overallStatus = overallStatus;
    }

    public String getCurrentStage() {
        return currentStage;
    }

    public void setCurrentStage(String currentStage) {
        this.currentStage = currentStage;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
