package com.coopcredit.credit.infrastructure.controller;

import com.coopcredit.credit.application.port.in.RegisterCreditApplicationUseCase;
import com.coopcredit.credit.domain.dto.command.RegisterCreditApplicationCommand;
import com.coopcredit.credit.domain.dto.response.CreditApplicationResponse;
import com.coopcredit.credit.domain.model.CreditApplication;
import com.coopcredit.credit.infrastructure.controller.dto.RegisterCreditApplicationRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/credit-applications")
@RequiredArgsConstructor
public class CreditApplicationController {

        private final RegisterCreditApplicationUseCase registerCreditApplicationUseCase;

        @PostMapping
        @PreAuthorize("hasAnyRole('AFFILIATE', 'ADMIN')")
        public ResponseEntity<CreditApplicationResponse> registerCreditApplication(
                        @Valid @RequestBody RegisterCreditApplicationRequest request) {

                // Convert Infrastructure DTO to Domain Command
                RegisterCreditApplicationCommand command = new RegisterCreditApplicationCommand(
                                request.getAffiliateId(),
                                request.getAmount(),
                                request.getTerm());

                // Execute use case
                CreditApplication application = registerCreditApplicationUseCase.registerCreditApplication(
                                command.affiliateId(),
                                command.amount(),
                                command.term());

                // Convert Domain Model to Domain Response
                CreditApplicationResponse response = new CreditApplicationResponse(
                                application.getId(),
                                application.getAffiliateId(),
                                application.getAmount(),
                                application.getTerm(),
                                application.getStatus(),
                                application.getCreatedAt());

                return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }
}
