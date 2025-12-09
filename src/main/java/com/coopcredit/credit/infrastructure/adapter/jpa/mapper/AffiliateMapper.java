package com.coopcredit.credit.infrastructure.adapter.jpa.mapper;

import com.coopcredit.credit.domain.model.Affiliate;
import com.coopcredit.credit.infrastructure.adapter.jpa.entity.AffiliateEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AffiliateMapper {
    Affiliate toDomain(AffiliateEntity entity);

    AffiliateEntity toEntity(Affiliate domain);
}
