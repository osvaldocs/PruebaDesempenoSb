package com.coopcredit.credit.application.port.out;

import com.coopcredit.credit.domain.model.RiskEvaluation;

public interface RiskEvaluationRepositoryPort {
    RiskEvaluation save(RiskEvaluation evaluation);
}
