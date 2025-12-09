package com.coopcredit.credit.application.service;

import com.coopcredit.credit.application.port.in.RegisterAffiliateUseCase;
import com.coopcredit.credit.application.port.out.AffiliateRepositoryPort;
import com.coopcredit.credit.domain.model.Affiliate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegisterAffiliateService implements RegisterAffiliateUseCase {

    private final AffiliateRepositoryPort affiliateRepository;

    @Override
    @Transactional
    public Affiliate registerAffiliate(Affiliate affiliate) {
        if (affiliateRepository.findByDocument(affiliate.getDocument()).isPresent()) {
            throw new IllegalArgumentException("Affiliate with this document already exists");
        }
        return affiliateRepository.save(affiliate);
    }
}
