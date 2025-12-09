package com.coopcredit.credit.domain.model;

import com.coopcredit.credit.domain.exception.DomainException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Affiliate {
    private Long id;
    private String name;
    private String document;
    private String email;
    private Double salary;
    private LocalDate registrationDate;
    private boolean active;

    public Affiliate() {
    }

    public Affiliate(Long id, String name, String document, String email,
            Double salary, LocalDate registrationDate, boolean active) {
        this.id = id;
        this.name = name;
        this.document = document;
        this.email = email;
        this.salary = salary;
        this.registrationDate = registrationDate;
        this.active = active;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDocument() {
        return document;
    }

    public String getEmail() {
        return email;
    }

    public Double getSalary() {
        return salary;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public boolean isActive() {
        return active;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Business logic
    public boolean hasMinimumSeniority(int minimumMonths) {
        if (registrationDate == null) {
            return false;
        }
        long months = ChronoUnit.MONTHS.between(registrationDate, LocalDate.now());
        return months >= minimumMonths;
    }
}
