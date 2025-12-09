package com.coopcredit.credit.infrastructure.adapter.rest;

import com.coopcredit.credit.application.port.out.RiskEvaluationPort;
import com.coopcredit.credit.domain.model.RiskEvaluation;
import com.coopcredit.credit.domain.model.enums.EvaluationStatus;
import com.coopcredit.credit.domain.model.enums.RiskLevel;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class RiskEvaluationRestAdapter implements RiskEvaluationPort {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String RISK_SERVICE_URL = "http://localhost:8081/risk-evaluation";

    @Override
    public RiskEvaluation evaluateRisk(String document) {
        RiskRequest request = new RiskRequest();
        request.setDocument(document);

        RiskResponse response = restTemplate.postForObject(
                RISK_SERVICE_URL,
                request,
                RiskResponse.class);

        if (response == null) {
            throw new RuntimeException("Failed to evaluate risk");
        }

        // Map nivelRiesgo string to RiskLevel enum
        RiskLevel riskLevel = mapRiskLevel(response.getRiskLevel());

        // Determine status based on risk level
        EvaluationStatus status = (riskLevel == RiskLevel.LOW || riskLevel == RiskLevel.MEDIUM)
                ? EvaluationStatus.APPROVED
                : EvaluationStatus.REJECTED;

        RiskEvaluation riskEvaluation = new RiskEvaluation();
        riskEvaluation.setScore(response.getScore());
        riskEvaluation.setRiskLevel(riskLevel);
        riskEvaluation.setStatus(status);
        riskEvaluation.setReason(response.getDetail());

        return riskEvaluation;
    }

    private RiskLevel mapRiskLevel(String riskLevelStr) {
        if (riskLevelStr == null) {
            return RiskLevel.HIGH;
        }
        return switch (riskLevelStr.toUpperCase()) {
            case "LOW" -> RiskLevel.LOW;
            case "MEDIUM" -> RiskLevel.MEDIUM;
            case "HIGH" -> RiskLevel.HIGH;
            default -> RiskLevel.HIGH;
        };
    }

    @Data
    private static class RiskRequest {
        private String document;
    }

    @Data
    private static class RiskResponse {
        private String document;
        private Integer score;
        private String riskLevel;
        private String detail;
    }
}
