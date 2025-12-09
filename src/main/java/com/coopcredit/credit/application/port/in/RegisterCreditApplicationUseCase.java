package com.coopcredit.credit.application.port.in;

import com.coopcredit.credit.domain.model.CreditApplication;

public interface RegisterCreditApplicationUseCase {
    CreditApplication registerCreditApplication(Long affiliateId, Double amount, Integer term);
}
