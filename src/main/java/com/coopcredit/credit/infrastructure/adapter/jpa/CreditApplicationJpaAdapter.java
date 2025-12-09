package com.coopcredit.credit.infrastructure.adapter.jpa;

import com.coopcredit.credit.application.port.out.CreditApplicationRepositoryPort;
import com.coopcredit.credit.domain.model.CreditApplication;
import com.coopcredit.credit.infrastructure.adapter.jpa.entity.CreditApplicationEntity;
import com.coopcredit.credit.infrastructure.adapter.jpa.mapper.CreditApplicationMapper;
import com.coopcredit.credit.infrastructure.adapter.jpa.repository.CreditApplicationJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CreditApplicationJpaAdapter implements CreditApplicationRepositoryPort {

    private final CreditApplicationJpaRepository jpaRepository;
    private final CreditApplicationMapper mapper;

    @Override
    public CreditApplication save(CreditApplication application) {
        CreditApplicationEntity entity = mapper.toEntity(application);
        CreditApplicationEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<CreditApplication> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
}
