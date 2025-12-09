package com.coopcredit.credit.domain.dto.response;

import java.time.LocalDate;

public record AffiliateResponse(
        Long id,
        String name,
        String document,
        String email,
        Double salary,
        LocalDate registrationDate,
        boolean active) {
}
