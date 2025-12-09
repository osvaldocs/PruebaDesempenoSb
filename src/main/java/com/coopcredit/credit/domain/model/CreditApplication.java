package com.coopcredit.credit.domain.model;

import com.coopcredit.credit.domain.exception.DomainException;
import com.coopcredit.credit.domain.model.enums.ApplicationStatus;

import java.time.LocalDateTime;

public class CreditApplication {
    private Long id;
    private Long affiliateId;
    private Double amount;
    private Integer term; // in months
    private ApplicationStatus status;
    private LocalDateTime createdAt;
    private RiskEvaluation riskEvaluation;

    public CreditApplication() {
    }

    public CreditApplication(Long id, Long affiliateId, Double amount, Integer term,
            ApplicationStatus status, LocalDateTime createdAt,
            RiskEvaluation riskEvaluation) {
        this.id = id;
        this.affiliateId = affiliateId;
        this.amount = amount;
        this.term = term;
        this.status = status;
        this.createdAt = createdAt;
        this.riskEvaluation = riskEvaluation;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public Long getAffiliateId() {
        return affiliateId;
    }

    public Double getAmount() {
        return amount;
    }

    public Integer getTerm() {
        return term;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public RiskEvaluation getRiskEvaluation() {
        return riskEvaluation;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setAffiliateId(Long affiliateId) {
        this.affiliateId = affiliateId;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public void setTerm(Integer term) {
        this.term = term;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setRiskEvaluation(RiskEvaluation riskEvaluation) {
        this.riskEvaluation = riskEvaluation;
    }

    // Business logic methods
    public void approve() {
        if (this.status != ApplicationStatus.PENDING) {
            throw new DomainException("Only PENDING applications can be approved");
        }
        this.status = ApplicationStatus.APPROVED;
    }

    public void reject() {
        if (this.status != ApplicationStatus.PENDING) {
            throw new DomainException("Only PENDING applications can be rejected");
        }
        this.status = ApplicationStatus.REJECTED;
    }

    /**
     * Validates business rules for credit application.
     * Ensures the application meets all required criteria before processing.
     */
    public void validateBusinessRules(Affiliate affiliate) {
        // Affiliate must be active
        if (!affiliate.isActive()) {
            throw new DomainException("Cannot create credit application for inactive affiliate");
        }

        // Minimum seniority requirement
        if (!affiliate.hasMinimumSeniority(6)) {
            throw new DomainException("Affiliate must have at least 6 months of seniority");
        }

        // Debt-to-income ratio validation
        double monthlyPayment = this.amount / this.term;
        double monthlySalary = affiliate.getSalary();
        double debtToIncomeRatio = (monthlyPayment / monthlySalary) * 100;

        if (debtToIncomeRatio > 40) {
            throw new DomainException(
                    String.format("Debt-to-income ratio (%.2f%%) exceeds maximum allowed (40%%)", debtToIncomeRatio));
        }

        // Maximum credit amount validation
        double maxCreditAmount = affiliate.getSalary() * 20;
        if (this.amount > maxCreditAmount) {
            throw new DomainException(
                    String.format("Credit amount (%.2f) exceeds maximum allowed (%.2f)", this.amount, maxCreditAmount));
        }
    }
}
