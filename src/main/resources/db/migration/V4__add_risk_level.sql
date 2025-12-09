-- V4: Add risk_level column to risk_evaluations table
-- This migration adds the new risk_level enum column to support the classification:
-- LOW (701-950), MEDIUM (501-700), HIGH (300-500)

ALTER TABLE risk_evaluations 
ADD COLUMN risk_level VARCHAR(50);

-- Update existing records to have a default value
UPDATE risk_evaluations 
SET risk_level = 'MEDIUM' 
WHERE risk_level IS NULL;
