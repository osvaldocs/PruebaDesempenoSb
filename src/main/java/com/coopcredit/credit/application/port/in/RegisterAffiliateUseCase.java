package com.coopcredit.credit.application.port.in;

import com.coopcredit.credit.domain.model.Affiliate;

public interface RegisterAffiliateUseCase {
    Affiliate registerAffiliate(Affiliate affiliate);
}
