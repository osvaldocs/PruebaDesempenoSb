package com.coopcredit.credit.domain.dto.response;

import com.coopcredit.credit.domain.model.enums.ApplicationStatus;

import java.time.LocalDateTime;

public record CreditApplicationResponse(
        Long id,
        Long affiliateId,
        Double amount,
        Integer term,
        ApplicationStatus status,
        LocalDateTime createdAt) {
}
