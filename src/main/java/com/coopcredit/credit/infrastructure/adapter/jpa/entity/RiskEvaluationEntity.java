package com.coopcredit.credit.infrastructure.adapter.jpa.entity;

import com.coopcredit.credit.domain.model.enums.EvaluationStatus;
import com.coopcredit.credit.domain.model.enums.RiskLevel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "risk_evaluations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RiskEvaluationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer score;

    @Enumerated(EnumType.STRING)
    @Column(name = "risk_level")
    private RiskLevel riskLevel;

    @Enumerated(EnumType.STRING)
    private EvaluationStatus status;

    private String reason;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id")
    private CreditApplicationEntity application;
}
