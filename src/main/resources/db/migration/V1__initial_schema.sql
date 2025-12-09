-- V1: Initial Schema for CoopCredit System
-- Creates core tables: users, affiliates, credit_applications, risk_evaluations

-- Users table (for authentication)
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100),
    role VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Affiliates table
CREATE TABLE affiliates (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    document VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100),
    salary DECIMAL(15,2),
    registration_date DATE DEFAULT CURRENT_DATE,
    active BOOLEAN DEFAULT true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Credit applications table
CREATE TABLE credit_applications (
    id BIGSERIAL PRIMARY KEY,
    affiliate_id BIGINT NOT NULL,
    amount DECIMAL(15,2) NOT NULL,
    term INTEGER NOT NULL, -- in months
    status VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_affiliate FOREIGN KEY (affiliate_id) REFERENCES affiliates(id)
);

-- Risk evaluations table
CREATE TABLE risk_evaluations (
    id BIGSERIAL PRIMARY KEY,
    application_id BIGINT UNIQUE NOT NULL,
    score INTEGER NOT NULL,
    status VARCHAR(50) NOT NULL,
    reason VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_application FOREIGN KEY (application_id) REFERENCES credit_applications(id)
);

-- Indexes for performance
CREATE INDEX idx_affiliates_document ON affiliates(document);
CREATE INDEX idx_applications_affiliate ON credit_applications(affiliate_id);
CREATE INDEX idx_applications_status ON credit_applications(status);
CREATE INDEX idx_risk_application ON risk_evaluations(application_id);
