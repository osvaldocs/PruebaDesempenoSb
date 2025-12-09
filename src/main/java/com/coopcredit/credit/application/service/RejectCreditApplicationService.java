package com.coopcredit.credit.application.service;

import com.coopcredit.credit.application.port.in.RejectCreditApplicationUseCase;
import com.coopcredit.credit.application.port.out.CreditApplicationRepositoryPort;
import com.coopcredit.credit.domain.model.CreditApplication;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RejectCreditApplicationService implements RejectCreditApplicationUseCase {

    private final CreditApplicationRepositoryPort repositoryPort;

    @Override
    @Transactional
    public void rejectCreditApplication(Long applicationId) {
        CreditApplication application = repositoryPort.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        application.reject();
        repositoryPort.save(application);
    }
}
