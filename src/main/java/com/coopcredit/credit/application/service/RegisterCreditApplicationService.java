package com.coopcredit.credit.application.service;

import com.coopcredit.credit.application.port.in.ApproveCreditApplicationUseCase;
import com.coopcredit.credit.application.port.in.RegisterCreditApplicationUseCase;
import com.coopcredit.credit.application.port.in.RejectCreditApplicationUseCase;
import com.coopcredit.credit.application.port.out.AffiliateRepositoryPort;
import com.coopcredit.credit.application.port.out.CreditApplicationRepositoryPort;
import com.coopcredit.credit.application.port.out.RiskEvaluationPort;
import com.coopcredit.credit.application.port.out.RiskEvaluationRepositoryPort;
import com.coopcredit.credit.domain.model.Affiliate;
import com.coopcredit.credit.domain.model.CreditApplication;
import com.coopcredit.credit.domain.model.RiskEvaluation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegisterCreditApplicationService implements RegisterCreditApplicationUseCase {

    private final CreditApplicationRepositoryPort applicationRepository;
    private final AffiliateRepositoryPort affiliateRepository;
    private final RiskEvaluationPort riskEvaluationPort;
    private final RiskEvaluationRepositoryPort riskEvaluationRepository;
    private final ApproveCreditApplicationUseCase approveUseCase;
    private final RejectCreditApplicationUseCase rejectUseCase;

    @Override
    @Transactional
    public CreditApplication registerCreditApplication(Long affiliateId, Double amount, Integer term) {
        // Validate affiliate existence
        Affiliate affiliate = affiliateRepository.findById(affiliateId)
                .orElseThrow(() -> new RuntimeException("Affiliate not found with id: " + affiliateId));

        // Initialize pending application
        CreditApplication application = new CreditApplication();
        application.setAffiliateId(affiliateId);
        application.setAmount(amount);
        application.setTerm(term);
        application.setStatus(com.coopcredit.credit.domain.model.enums.ApplicationStatus.PENDING);
        application.setCreatedAt(java.time.LocalDateTime.now());

        // Validate domain business rules
        application.validateBusinessRules(affiliate);

        application = applicationRepository.save(application);

        // Perform risk evaluation
        RiskEvaluation riskEvaluation = riskEvaluationPort.evaluateRisk(affiliate.getDocument());
        riskEvaluation.setApplicationId(application.getId());

        // Persist risk evaluation results
        riskEvaluation = riskEvaluationRepository.save(riskEvaluation);
        application.setRiskEvaluation(riskEvaluation);

        // Process automatic approval/rejection based on risk
        if (riskEvaluation.getStatus() == com.coopcredit.credit.domain.model.enums.EvaluationStatus.APPROVED) {
            approveUseCase.approveCreditApplication(application.getId());
        } else {
            rejectUseCase.rejectCreditApplication(application.getId());
        }

        return applicationRepository.findById(application.getId()).orElse(application);
    }
}
