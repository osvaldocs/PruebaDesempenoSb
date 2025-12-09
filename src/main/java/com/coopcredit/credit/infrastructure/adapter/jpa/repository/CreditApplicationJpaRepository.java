package com.coopcredit.credit.infrastructure.adapter.jpa.repository;

import com.coopcredit.credit.infrastructure.adapter.jpa.entity.CreditApplicationEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CreditApplicationJpaRepository extends JpaRepository<CreditApplicationEntity, Long> {

    @EntityGraph(attributePaths = { "affiliate", "riskEvaluation" })
    Optional<CreditApplicationEntity> findWithRelationsById(Long id);

    @Query("SELECT c FROM CreditApplicationEntity c " +
            "JOIN FETCH c.affiliate " +
            "LEFT JOIN FETCH c.riskEvaluation " +
            "WHERE c.status = 'PENDING'")
    List<CreditApplicationEntity> findPendingWithRelations();

    @Query("SELECT c FROM CreditApplicationEntity c " +
            "JOIN FETCH c.affiliate " +
            "WHERE c.affiliate.id = :affiliateId")
    List<CreditApplicationEntity> findByAffiliateIdWithAffiliate(Long affiliateId);
}
