package com.coopcredit.credit.domain.model;

import com.coopcredit.credit.domain.model.enums.EvaluationStatus;
import com.coopcredit.credit.domain.model.enums.RiskLevel;

public class RiskEvaluation {
    private Long id;
    private Long applicationId;
    private Integer score;
    private RiskLevel riskLevel; // LOW, MEDIUM, HIGH
    private EvaluationStatus status; // APPROVED, REJECTED
    private String reason;

    public RiskEvaluation() {
    }

    public RiskEvaluation(Long id, Long applicationId, Integer score, RiskLevel riskLevel,
            EvaluationStatus status, String reason) {
        this.id = id;
        this.applicationId = applicationId;
        this.score = score;
        this.riskLevel = riskLevel;
        this.status = status;
        this.reason = reason;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public Integer getScore() {
        return score;
    }

    public RiskLevel getRiskLevel() {
        return riskLevel;
    }

    public EvaluationStatus getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public void setRiskLevel(RiskLevel riskLevel) {
        this.riskLevel = riskLevel;
    }

    public void setStatus(EvaluationStatus status) {
        this.status = status;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
