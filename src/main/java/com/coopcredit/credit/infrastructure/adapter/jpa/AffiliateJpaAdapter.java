package com.coopcredit.credit.infrastructure.adapter.jpa;

import com.coopcredit.credit.application.port.out.AffiliateRepositoryPort;
import com.coopcredit.credit.domain.model.Affiliate;
import com.coopcredit.credit.infrastructure.adapter.jpa.entity.AffiliateEntity;
import com.coopcredit.credit.infrastructure.adapter.jpa.mapper.AffiliateMapper;
import com.coopcredit.credit.infrastructure.adapter.jpa.repository.AffiliateJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AffiliateJpaAdapter implements AffiliateRepositoryPort {

    private final AffiliateJpaRepository jpaRepository;
    private final AffiliateMapper mapper;

    @Override
    public Affiliate save(Affiliate affiliate) {
        AffiliateEntity entity = mapper.toEntity(affiliate);
        AffiliateEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Affiliate> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Optional<Affiliate> findByDocument(String document) {
        return jpaRepository.findByDocument(document)
                .map(mapper::toDomain);
    }
}
