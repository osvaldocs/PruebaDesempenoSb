package com.coopcredit.credit.infrastructure.adapter.jpa.mapper;

import com.coopcredit.credit.domain.model.RiskEvaluation;
import com.coopcredit.credit.infrastructure.adapter.jpa.entity.RiskEvaluationEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RiskEvaluationMapper {
    RiskEvaluation toDomain(RiskEvaluationEntity entity);

    RiskEvaluationEntity toEntity(RiskEvaluation domain);
}
