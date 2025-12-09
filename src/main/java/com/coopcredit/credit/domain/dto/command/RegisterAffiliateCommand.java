package com.coopcredit.credit.domain.dto.command;

public record RegisterAffiliateCommand(
        String name,
        String document,
        String email,
        Double salary) {
}
