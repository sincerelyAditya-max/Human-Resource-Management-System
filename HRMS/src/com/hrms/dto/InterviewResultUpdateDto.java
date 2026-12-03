package com.hrms.dto;

public class InterviewResultUpdateDto {
    private String result; // SELECTED, REJECTED
    private String remarks;
    private Integer rating; // 1-5
    private Boolean isFinalRound = false; // If true and SELECTED, candidate status moves to SELECTED

    public InterviewResultUpdateDto() {}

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

    public Boolean getIsFinalRound() {
        return isFinalRound;
    }

    public void setIsFinalRound(Boolean finalRound) {
        isFinalRound = finalRound;
    }
}
