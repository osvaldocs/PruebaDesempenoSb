package com.coopcredit.credit.infrastructure.controller.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterAffiliateRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 200, message = "Name must be between 3 and 200 characters")
    private String name;

    @NotBlank(message = "Document is required")
    @Pattern(regexp = "^[0-9]{6,20}$", message = "Document must contain only digits and be 6-20 characters long")
    private String document;

    @Email(message = "Email must be valid")
    private String email;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be greater than 0")
    @DecimalMin(value = "0.01", message = "Salary must be at least 0.01")
    private Double salary;
}
