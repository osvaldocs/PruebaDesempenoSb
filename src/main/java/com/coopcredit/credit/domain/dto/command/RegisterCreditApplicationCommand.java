package com.coopcredit.credit.domain.dto.command;

public record RegisterCreditApplicationCommand(
        Long affiliateId,
        Double amount,
        Integer term) {
}
