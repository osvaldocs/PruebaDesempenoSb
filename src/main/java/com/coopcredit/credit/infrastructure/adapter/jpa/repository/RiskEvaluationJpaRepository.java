package com.coopcredit.credit.infrastructure.adapter.jpa.repository;

import com.coopcredit.credit.infrastructure.adapter.jpa.entity.RiskEvaluationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RiskEvaluationJpaRepository extends JpaRepository<RiskEvaluationEntity, Long> {
}
