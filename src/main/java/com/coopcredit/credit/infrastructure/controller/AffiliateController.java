package com.coopcredit.credit.infrastructure.controller;

import com.coopcredit.credit.application.port.in.RegisterAffiliateUseCase;
import com.coopcredit.credit.domain.dto.command.RegisterAffiliateCommand;
import com.coopcredit.credit.domain.dto.response.AffiliateResponse;
import com.coopcredit.credit.domain.model.Affiliate;
import com.coopcredit.credit.infrastructure.controller.dto.RegisterAffiliateRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/affiliates")
@RequiredArgsConstructor
public class AffiliateController {

    private final RegisterAffiliateUseCase registerAffiliateUseCase;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AffiliateResponse> registerAffiliate(@Valid @RequestBody RegisterAffiliateRequest request) {
        // Convert Infrastructure DTO to Domain Command
        RegisterAffiliateCommand command = new RegisterAffiliateCommand(
                request.getName(),
                request.getDocument(),
                request.getEmail(),
                request.getSalary());

        // Convert Command to Domain Model
        Affiliate affiliate = new Affiliate();
        affiliate.setName(command.name());
        affiliate.setDocument(command.document());
        affiliate.setEmail(command.email());
        affiliate.setSalary(command.salary());
        affiliate.setRegistrationDate(LocalDate.now());
        affiliate.setActive(true);

        Affiliate registered = registerAffiliateUseCase.registerAffiliate(affiliate);

        // Convert Domain Model to Domain Response
        AffiliateResponse response = new AffiliateResponse(
                registered.getId(),
                registered.getName(),
                registered.getDocument(),
                registered.getEmail(),
                registered.getSalary(),
                registered.getRegistrationDate(),
                registered.isActive());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
