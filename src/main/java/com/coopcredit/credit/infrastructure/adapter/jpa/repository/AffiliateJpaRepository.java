package com.coopcredit.credit.infrastructure.adapter.jpa.repository;

import com.coopcredit.credit.infrastructure.adapter.jpa.entity.AffiliateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AffiliateJpaRepository extends JpaRepository<AffiliateEntity, Long> {
    Optional<AffiliateEntity> findByDocument(String document);
}
