package com.coopcredit.risk;

import lombok.Data;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
public class RiskEvaluationController {

    @PostMapping("/risk-evaluation")
    public RiskEvaluationResponse evaluateRisk(@RequestBody RiskEvaluationRequest request) {
        // Generate consistent score based on document hash (300-950 range)
        int hash = Math.abs(Objects.hash(request.getDocument()));
        int score = 300 + (hash % 651); // Score between 300-950

        // Classify risk level based on score
        String riskLevel;
        String detail;

        if (score >= 300 && score <= 500) {
            riskLevel = "HIGH";
            detail = "Poor credit history. High risk of default.";
        } else if (score >= 501 && score <= 700) {
            riskLevel = "MEDIUM";
            detail = "Moderate credit history. Requires additional analysis.";
        } else { // 701-950
            riskLevel = "LOW";
            detail = "Excellent credit history. Low risk of default.";
        }

        RiskEvaluationResponse response = new RiskEvaluationResponse();
        response.setDocument(request.getDocument());
        response.setScore(score);
        response.setRiskLevel(riskLevel);
        response.setDetail(detail);

        return response;
    }

    @Data
    public static class RiskEvaluationRequest {
        private String document;
        private Double amount;
        private Integer term;
    }

    @Data
    public static class RiskEvaluationResponse {
        private String document;
        private Integer score;
        private String riskLevel;
        private String detail;
    }
}
