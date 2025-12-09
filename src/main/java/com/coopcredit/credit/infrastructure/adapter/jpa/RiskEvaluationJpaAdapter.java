package com.coopcredit.credit.infrastructure.adapter.jpa;

import com.coopcredit.credit.application.port.out.RiskEvaluationRepositoryPort;
import com.coopcredit.credit.domain.model.RiskEvaluation;
import com.coopcredit.credit.infrastructure.adapter.jpa.entity.RiskEvaluationEntity;
import com.coopcredit.credit.infrastructure.adapter.jpa.mapper.RiskEvaluationMapper;
import com.coopcredit.credit.infrastructure.adapter.jpa.repository.RiskEvaluationJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RiskEvaluationJpaAdapter implements RiskEvaluationRepositoryPort {

    private final RiskEvaluationJpaRepository jpaRepository;
    private final RiskEvaluationMapper mapper;

    @Override
    public RiskEvaluation save(RiskEvaluation evaluation) {
        RiskEvaluationEntity entity = mapper.toEntity(evaluation);
        RiskEvaluationEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
}
