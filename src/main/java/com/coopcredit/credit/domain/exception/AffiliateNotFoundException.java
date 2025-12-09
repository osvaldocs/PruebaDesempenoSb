package com.coopcredit.credit.domain.exception;

public class AffiliateNotFoundException extends RuntimeException {
    public AffiliateNotFoundException(Long id) {
        super("Affiliate not found with id: " + id);
    }
}
