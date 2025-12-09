package com.coopcredit.credit.domain.exception;

public class CreditApplicationNotFoundException extends RuntimeException {
    public CreditApplicationNotFoundException(Long id) {
        super("Credit application not found with id: " + id);
    }
}
