package com.coopcredit.credit.application.port.out;

import com.coopcredit.credit.domain.model.RiskEvaluation;

public interface RiskEvaluationPort {
    RiskEvaluation evaluateRisk(String document);
}
