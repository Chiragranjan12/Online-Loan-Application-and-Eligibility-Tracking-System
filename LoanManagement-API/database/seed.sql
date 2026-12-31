-- Sample rules only. Change them to match your project report.
INSERT INTO loan_types (code, name, description, min_amount, max_amount, min_tenure_months, max_tenure_months,
    interest_rate, min_age, max_age, min_monthly_income, max_foir_percent, min_credit_score, active) VALUES
('PERSONAL',  'Personal Loan',  'For personal expenses',   50000,  1500000,  12,  60, 12.50, 21, 60, 25000, 50, 700, TRUE),
('HOME',      'Home Loan',      'To buy or build a house', 500000, 10000000, 60, 300,  8.60, 21, 65, 40000, 55, 700, TRUE),
('EDUCATION', 'Education Loan', 'For higher studies',      100000, 4000000,  12, 180, 10.00, 18, 35, 20000, 50, 650, TRUE),
('VEHICLE',   'Vehicle Loan',   'For a car or bike',       50000,  2500000,  12,  84,  9.50, 21, 65, 20000, 50, 650, TRUE);
