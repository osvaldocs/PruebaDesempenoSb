-- V3: Initial Data Seed
-- Inserts test data: users, affiliates, and initial applications

-- Insert users with different roles
-- Password: 'password123' (hashed with BCrypt)
INSERT INTO users (username, password, email, role) VALUES
('admin', '$2a$10$xdbKoM48VySZqVSU/cSlVeJn0VcF/T55RvvLYV9.WJVqLLpZ4vH1e', 'admin@coopcredit.com', 'ROLE_ADMIN'),
('analyst1', '$2a$10$xdbKoM48VySZqVSU/cSlVeJn0VcF/T55RvvLYV9.WJVqLLpZ4vH1e', 'analyst1@coopcredit.com', 'ROLE_ANALYST'),
('affiliate1', '$2a$10$xdbKoM48VySZqVSU/cSlVeJn0VcF/T55RvvLYV9.WJVqLLpZ4vH1e', 'affiliate1@email.com', 'ROLE_AFFILIATE');

-- Insert sample affiliates (with registration_date 6 months ago for seniority eligibility)
INSERT INTO affiliates (name, document, email, salary, registration_date, active) VALUES
('Juan Pérez García', '12345678', 'juan.perez@email.com', 2500000.00, CURRENT_DATE - INTERVAL '6 months', true),
('María López Rodríguez', '87654321', 'maria.lopez@email.com', 3200000.00, CURRENT_DATE - INTERVAL '1 year', true),
('Carlos Martínez Silva', '11223344', 'carlos.martinez@email.com', 1800000.00, CURRENT_DATE - INTERVAL '4 months', true),
('Ana Gómez Torres', '44332211', 'ana.gomez@email.com', 4500000.00, CURRENT_DATE - INTERVAL '2 years', true),
('Pedro Ramírez Cruz', '99887766', 'pedro.ramirez@email.com', 2800000.00, CURRENT_DATE - INTERVAL '1 month', false); -- Inactive + low seniority

-- Insert sample credit applications
INSERT INTO credit_applications (affiliate_id, amount, term, status, created_at) VALUES
(1, 5000000.00, 24, 'PENDING', CURRENT_TIMESTAMP - INTERVAL '2 days'),
(2, 10000000.00, 36, 'APPROVED', CURRENT_TIMESTAMP - INTERVAL '5 days'),
(3, 3000000.00, 12, 'PENDING', CURRENT_TIMESTAMP - INTERVAL '1 day'),
(4, 15000000.00, 48, 'APPROVED', CURRENT_TIMESTAMP - INTERVAL '10 days');

-- Insert risk evaluations for approved applications
INSERT INTO risk_evaluations (application_id, score, status, reason, created_at) VALUES
(2, 85, 'APPROVED', 'High credit score, stable income', CURRENT_TIMESTAMP - INTERVAL '5 days'),
(4, 92, 'APPROVED', 'Excellent credit history', CURRENT_TIMESTAMP - INTERVAL '10 days');

-- Display summary
DO $$
BEGIN
    RAISE NOTICE 'Seed data inserted successfully:';
    RAISE NOTICE '- 3 users (admin, analyst, affiliate)';
    RAISE NOTICE '- 5 affiliates (4 active, 1 inactive)';
    RAISE NOTICE '- 4 credit applications (2 approved, 2 pending)';
    RAISE NOTICE '- 2 risk evaluations';
    RAISE NOTICE 'Default password for all users: password123';
END $$;
