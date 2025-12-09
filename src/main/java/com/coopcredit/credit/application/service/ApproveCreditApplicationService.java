package com.coopcredit.credit.application.service;

import com.coopcredit.credit.application.port.in.ApproveCreditApplicationUseCase;
import com.coopcredit.credit.application.port.out.CreditApplicationRepositoryPort;
import com.coopcredit.credit.domain.model.CreditApplication;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ApproveCreditApplicationService implements ApproveCreditApplicationUseCase {

    private final CreditApplicationRepositoryPort repositoryPort;

    @Override
    @Transactional
    public void approveCreditApplication(Long applicationId) {
        CreditApplication application = repositoryPort.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        application.approve();
        repositoryPort.save(application);
    }
}
