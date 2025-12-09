-- V2: Enhanced relationships and constraints
-- Adds additional business rules and constraints

-- Add check constraints for business rules
ALTER TABLE affiliates 
    ADD CONSTRAINT chk_salary_positive CHECK (salary > 0);

ALTER TABLE credit_applications
    ADD CONSTRAINT chk_amount_positive CHECK (amount > 0),
    ADD CONSTRAINT chk_term_valid CHECK (term > 0 AND term <= 360);

ALTER TABLE risk_evaluations
    ADD CONSTRAINT chk_score_range CHECK (score >= 0 AND score <= 100);

-- Add audit columns
ALTER TABLE affiliates
    ADD COLUMN updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

ALTER TABLE credit_applications
    ADD COLUMN updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

-- Create function to update timestamps
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ language 'plpgsql';

-- Create triggers for automatic timestamp updates
CREATE TRIGGER update_affiliates_updated_at 
    BEFORE UPDATE ON affiliates 
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER update_applications_updated_at 
    BEFORE UPDATE ON credit_applications 
    FOR EACH ROW EXECUTE FUNCTION update_updated_at_column();

-- Add comments for documentation
COMMENT ON TABLE affiliates IS 'Members of the cooperative who can apply for credit';
COMMENT ON TABLE credit_applications IS 'Credit applications submitted by affiliates';
COMMENT ON TABLE risk_evaluations IS 'Risk assessments from external risk service';
COMMENT ON COLUMN affiliates.document IS 'Unique identification document (ID, passport, etc.)';
COMMENT ON COLUMN credit_applications.term IS 'Credit term in months';
COMMENT ON COLUMN risk_evaluations.score IS 'Risk score from 0-100 (higher is better)';
