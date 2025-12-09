package com.coopcredit.credit.infrastructure.adapter.jpa.mapper;

import com.coopcredit.credit.domain.model.CreditApplication;
import com.coopcredit.credit.infrastructure.adapter.jpa.entity.CreditApplicationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = { AffiliateMapper.class, RiskEvaluationMapper.class })
public interface CreditApplicationMapper {

    @Mapping(source = "affiliate.id", target = "affiliateId")
    CreditApplication toDomain(CreditApplicationEntity entity);

    @Mapping(source = "affiliateId", target = "affiliate.id")
    CreditApplicationEntity toEntity(CreditApplication domain);
}
