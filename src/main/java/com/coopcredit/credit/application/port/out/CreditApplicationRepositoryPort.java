package com.coopcredit.credit.application.port.out;

import com.coopcredit.credit.domain.model.CreditApplication;
import java.util.Optional;

public interface CreditApplicationRepositoryPort {
    CreditApplication save(CreditApplication application);

    Optional<CreditApplication> findById(Long id);
}
