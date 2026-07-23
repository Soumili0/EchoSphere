-- ============================================================
-- EcoSphere ESG Platform | Seed Data | v1.0.0
-- Run AFTER schema.sql:
--   mysql -u root -p ecosphere_db < seed.sql
-- ============================================================

USE ecosphere_db;

-- ============================================================
-- 1. DEPARTMENTS
-- ============================================================
INSERT INTO departments (id, name, code, head_name, parent_id, employee_count, status) VALUES
(1,  'Corporate',              'CORP',    'CEO',               NULL, 5,  'ACTIVE'),
(2,  'Engineering',            'ENG',     'Arjun Sharma',      1,    40, 'ACTIVE'),
(3,  'Human Resources',        'HR',      'Priya Mehta',       1,    10, 'ACTIVE'),
(4,  'Finance',                'FIN',     'Rahul Das',         1,    12, 'ACTIVE'),
(5,  'Operations',             'OPS',     'Sunita Rao',        1,    25, 'ACTIVE'),
(6,  'Supply Chain',           'SCM',     'Amit Ghosh',        5,    18, 'ACTIVE'),
(7,  'Manufacturing',          'MFG',     'Deepa Nair',        5,    35, 'ACTIVE'),
(8,  'ESG & Sustainability',   'ESG',     'Kavya Reddy',       1,    8,  'ACTIVE'),
(9,  'Legal & Compliance',     'LEGAL',   'Rohan Joshi',       1,    6,  'ACTIVE'),
(10, 'Information Technology', 'IT',      'Neha Kulkarni',     2,    20, 'ACTIVE');

-- ============================================================
-- 2. USERS
-- Passwords are BCrypt of:
--   admin@ecosphere.com   -> Admin@1234
--   manager@ecosphere.com -> Manager@1234
--   hr@ecosphere.com      -> Hr@12345!
--   employee1@ecosphere.com -> Emp@12345
--   auditor@ecosphere.com  -> Audit@1234
-- Generate fresh hashes via: https://bcrypt-generator.com (cost 12)
-- The hashes below are pre-computed for cost=12
-- ============================================================
INSERT INTO users
  (id, employee_id, first_name, last_name, email, password_hash, role, department_id,
   job_title, gender, date_of_joining, is_active, email_verified, xp_points, redeemable_points)
VALUES
(1, 'EMP-001', 'Super',  'Admin',   'admin@ecosphere.com',
 '$2a$12$92ePKN9xSa1asFb5m8aKLensBb.IiGJvkRFqeKB2QFBrBt4QuvP/K',
 'SUPER_ADMIN', 1, 'Platform Administrator', 'MALE', '2022-01-01', 1, 1, 0, 0),

(2, 'EMP-002', 'Kavya',  'Reddy',   'manager@ecosphere.com',
 '$2a$12$5PjJxo3Yqy9XmQ1k8mFWu.VHkldtpC1cFN1xH6ZjA2Y3pCVWF/3qu',
 'ESG_MANAGER', 8, 'ESG Manager', 'FEMALE', '2022-03-15', 1, 1, 150, 150),

(3, 'EMP-003', 'Priya',  'Mehta',   'hr@ecosphere.com',
 '$2a$12$KdVbF/7NXy2LmqtCJ1PiMeBqbsP.nGoXH3sKUEY7k9AWV5mXLe3u2',
 'HR_MANAGER', 3, 'HR Manager', 'FEMALE', '2021-06-01', 1, 1, 80, 80),

(4, 'EMP-004', 'Arjun',  'Sharma',  'employee1@ecosphere.com',
 '$2a$12$x9XcQ/H2L.Kv7PpFmB3kauqOZhFt5Z4RmdAD3XGo1eSBJFQ8QVNJK',
 'EMPLOYEE', 2, 'Senior Engineer', 'MALE', '2021-09-10', 1, 1, 320, 320),

(5, 'EMP-005', 'Rohan',  'Joshi',   'auditor@ecosphere.com',
 '$2a$12$bGzxNH5RaC6RZ4F4GpEHXeiLQP1mR3qNeACmxsFJcGxk9uVmcJVOq',
 'AUDITOR', 9, 'Compliance Auditor', 'MALE', '2022-07-01', 1, 1, 50, 50),

(6, 'EMP-006', 'Neha',   'Kulkarni','employee2@ecosphere.com',
 '$2a$12$x9XcQ/H2L.Kv7PpFmB3kauqOZhFt5Z4RmdAD3XGo1eSBJFQ8QVNJK',
 'EMPLOYEE', 10, 'DevOps Engineer', 'FEMALE', '2023-01-15', 1, 1, 210, 210),

(7, 'EMP-007', 'Amit',   'Ghosh',   'employee3@ecosphere.com',
 '$2a$12$x9XcQ/H2L.Kv7PpFmB3kauqOZhFt5Z4RmdAD3XGo1eSBJFQ8QVNJK',
 'EMPLOYEE', 6, 'Supply Chain Analyst', 'MALE', '2022-11-01', 1, 1, 95, 95),

(8, 'EMP-008', 'Sunita', 'Rao',     'employee4@ecosphere.com',
 '$2a$12$x9XcQ/H2L.Kv7PpFmB3kauqOZhFt5Z4RmdAD3XGo1eSBJFQ8QVNJK',
 'EMPLOYEE', 5, 'Operations Lead', 'FEMALE', '2020-08-20', 1, 1, 440, 440),

(9, 'EMP-009', 'Deepa',  'Nair',    'employee5@ecosphere.com',
 '$2a$12$x9XcQ/H2L.Kv7PpFmB3kauqOZhFt5Z4RmdAD3XGo1eSBJFQ8QVNJK',
 'EMPLOYEE', 7, 'Manufacturing Supervisor', 'FEMALE', '2021-02-14', 1, 1, 175, 175),

(10,'EMP-010', 'Rahul',  'Das',     'employee6@ecosphere.com',
 '$2a$12$x9XcQ/H2L.Kv7PpFmB3kauqOZhFt5Z4RmdAD3XGo1eSBJFQ8QVNJK',
 'EMPLOYEE', 4, 'Finance Analyst', 'MALE', '2023-05-10', 1, 1, 60, 60);

-- ============================================================
-- 3. NOTIFICATION SETTINGS (one row per user)
-- ============================================================
INSERT INTO notification_settings (user_id) VALUES (1),(2),(3),(4),(5),(6),(7),(8),(9),(10);

-- ============================================================
-- 4. CATEGORIES
-- ============================================================
INSERT INTO categories (id, name, code, type, description, status) VALUES
(1,  'Tree Plantation',        'CAT-CSR-01', 'CSR_ACTIVITY', 'Planting trees and green cover activities',     'ACTIVE'),
(2,  'Beach/River Cleanup',    'CAT-CSR-02', 'CSR_ACTIVITY', 'Community cleanup drives',                      'ACTIVE'),
(3,  'Food Drive',             'CAT-CSR-03', 'CSR_ACTIVITY', 'Donations and food distribution programs',      'ACTIVE'),
(4,  'Education Support',      'CAT-CSR-04', 'CSR_ACTIVITY', 'Tutoring, scholarship and skill development',   'ACTIVE'),
(5,  'Blood Donation',         'CAT-CSR-05', 'CSR_ACTIVITY', 'Blood donation camps',                          'ACTIVE'),
(6,  'Carbon Reduction',       'CAT-CH-01',  'CHALLENGE',    'Challenges to reduce personal carbon footprint','ACTIVE'),
(7,  'Energy Saving',          'CAT-CH-02',  'CHALLENGE',    'Energy conservation challenges',                'ACTIVE'),
(8,  'Waste Management',       'CAT-CH-03',  'CHALLENGE',    'Reduce, reuse and recycle challenges',          'ACTIVE'),
(9,  'Sustainable Transport',  'CAT-CH-04',  'CHALLENGE',    'Use public transport or cycle to work',         'ACTIVE'),
(10, 'Water Conservation',     'CAT-CH-05',  'CHALLENGE',    'Reduce water consumption challenges',           'ACTIVE'),
(11, 'General ESG',            'CAT-GEN-01', 'GENERAL',      'General ESG awareness category',                'ACTIVE');

-- ============================================================
-- 5. EMISSION FACTORS
-- ============================================================
INSERT INTO emission_factors (id, name, category, source_type, factor_value, unit, co2_unit, description, status) VALUES
(1, 'Electricity - Grid Average',  'Energy',       'EXPENSE',       0.000233, 'kWh',   'kgCO2e', 'Average grid electricity emission factor',     'ACTIVE'),
(2, 'Diesel Fuel',                 'Fleet',        'FLEET',         2.680000, 'litre', 'kgCO2e', 'Diesel combustion in vehicles',                'ACTIVE'),
(3, 'Petrol / Gasoline',           'Fleet',        'FLEET',         2.310000, 'litre', 'kgCO2e', 'Petrol combustion in vehicles',                'ACTIVE'),
(4, 'Natural Gas',                 'Energy',       'MANUFACTURING', 2.020000, 'kg',    'kgCO2e', 'Natural gas combustion in manufacturing',       'ACTIVE'),
(5, 'Air Travel - Short Haul',     'Travel',       'EXPENSE',       0.255000, 'km',    'kgCO2e', 'Flights under 3500 km per passenger',          'ACTIVE'),
(6, 'Air Travel - Long Haul',      'Travel',       'EXPENSE',       0.195000, 'km',    'kgCO2e', 'Flights over 3500 km per passenger',           'ACTIVE'),
(7, 'Paper (Office)',               'Materials',    'PURCHASE',      0.919000, 'kg',    'kgCO2e', 'Office paper production emission factor',      'ACTIVE'),
(8, 'Plastic Packaging',           'Materials',    'PURCHASE',      6.000000, 'kg',    'kgCO2e', 'Production of plastic packaging',              'ACTIVE'),
(9, 'Steel Production',            'Manufacturing','MANUFACTURING', 1.850000, 'kg',    'kgCO2e', 'Steel manufacturing emission factor',          'ACTIVE'),
(10,'Cement Production',           'Manufacturing','MANUFACTURING', 0.830000, 'kg',    'kgCO2e', 'Cement manufacturing emission factor',         'ACTIVE'),
(11,'Refrigerant R-410A Leakage',  'Operations',  'EXPENSE',    2088.000000, 'kg',    'kgCO2e', 'HFC refrigerant leakage GWP factor',           'ACTIVE'),
(12,'Water Treatment',             'Utilities',    'EXPENSE',       0.000344, 'litre', 'kgCO2e', 'Potable water treatment and supply',           'ACTIVE');

-- ============================================================
-- 6. ENVIRONMENTAL GOALS
-- ============================================================
INSERT INTO environmental_goals
  (id, title, description, department_id, target_value, current_value, unit, metric_type, start_date, end_date, status)
VALUES
(1, 'Reduce Scope 1 Emissions by 30%',
    'Reduce direct emissions from owned sources by 30% versus 2022 baseline',
    NULL, 30.00, 12.50, '%', 'CARBON_REDUCTION', '2024-01-01', '2024-12-31', 'ACTIVE'),
(2, 'Cut Office Energy Consumption',
    'Reduce electricity usage across all offices by 20%',
    1, 20.00, 8.00, '%', 'ENERGY_SAVING', '2024-01-01', '2024-12-31', 'ACTIVE'),
(3, 'Zero Plastic in Supply Chain',
    'Eliminate single-use plastics from supply chain packaging',
    6, 100.00, 35.00, '%', 'WASTE_REDUCTION', '2024-01-01', '2025-06-30', 'ACTIVE'),
(4, 'Reduce Fleet Diesel by 25%',
    'Transition 25% of fleet to EV or reduce diesel usage',
    5, 25.00, 5.00, '%', 'CARBON_REDUCTION', '2024-01-01', '2024-12-31', 'ACTIVE'),
(5, 'Water Recycling Target',
    'Achieve 40% water recycling in manufacturing operations',
    7, 40.00, 18.00, '%', 'WATER_SAVING', '2024-01-01', '2025-03-31', 'ACTIVE');

-- ============================================================
-- 7. CSR ACTIVITIES
-- ============================================================
INSERT INTO csr_activities
  (id, title, category_id, description, organizer_id, department_id,
   activity_date, deadline, points_reward, max_participants, evidence_required, status)
VALUES
(1, 'City Park Tree Plantation Drive',
    1, 'Plant 500 native trees in the city park. Bring your own gloves.',
    2, 8, '2024-09-15', '2024-09-10', 100, 50, 1, 'ACTIVE'),
(2, 'Marina Beach Cleanup Campaign',
    2, 'Join us to clean Marina Beach. Gear and bags provided.',
    3, 3, '2024-10-05', '2024-10-01', 80,  100, 1, 'ACTIVE'),
(3, 'Food for All — Monthly Drive',
    3, 'Help pack and distribute food boxes to 200 families.',
    2, 8, '2024-09-28', '2024-09-25', 60,  30,  0, 'ACTIVE'),
(4, 'STEM Education Outreach',
    4, 'Volunteer to teach Science & Maths to underprivileged students.',
    3, 3, '2024-10-12', '2024-10-08', 120, 20,  1, 'ACTIVE'),
(5, 'Blood Donation Camp — Q4',
    5, 'Annual blood donation camp at HQ. Free health checkup included.',
    2, 1, '2024-11-20', '2024-11-15', 150, 200, 0, 'DRAFT');

-- ============================================================
-- 8. BADGES
-- ============================================================
INSERT INTO badges (id, name, description, icon_url, unlock_rule, rule_value, category, status) VALUES
(1,  'Eco Starter',       'Earned your first 50 XP on the platform',           NULL, 'XP_THRESHOLD',    50,  'Environmental', 'ACTIVE'),
(2,  'Green Champion',    'Reached 200 XP through sustainability actions',      NULL, 'XP_THRESHOLD',    200, 'Environmental', 'ACTIVE'),
(3,  'Sustainability Hero','Crossed the 500 XP milestone',                      NULL, 'XP_THRESHOLD',    500, 'General',       'ACTIVE'),
(4,  'ESG Legend',        'Achieved 1000 XP — a true ESG leader',               NULL, 'XP_THRESHOLD',    1000,'General',       'ACTIVE'),
(5,  'First Challenge',   'Completed your very first challenge',                 NULL, 'CHALLENGE_COUNT', 1,   'Gamification',  'ACTIVE'),
(6,  'Challenge Veteran', 'Completed 5 sustainability challenges',               NULL, 'CHALLENGE_COUNT', 5,   'Gamification',  'ACTIVE'),
(7,  'Challenge Master',  'Completed 10 challenges',                             NULL, 'CHALLENGE_COUNT', 10,  'Gamification',  'ACTIVE'),
(8,  'CSR Volunteer',     'Participated in your first CSR activity',             NULL, 'CSR_COUNT',       1,   'Social',        'ACTIVE'),
(9,  'Community Builder', 'Participated in 5 CSR activities',                    NULL, 'CSR_COUNT',       5,   'Social',        'ACTIVE'),
(10, 'Social Star',       'Participated in 10 CSR activities — a true champion', NULL, 'CSR_COUNT',       10,  'Social',        'ACTIVE');

-- ============================================================
-- 9. REWARDS
-- ============================================================
INSERT INTO rewards (id, name, description, points_required, stock, category, expiry_date, status) VALUES
(1,  'Extra Day Off',          'One additional paid leave day',                     500,  20,  'Wellness',   '2025-12-31', 'ACTIVE'),
(2,  'Amazon Gift Voucher ₹500','Amazon gift card worth ₹500',                       200,  50,  'Shopping',   '2025-06-30', 'ACTIVE'),
(3,  'Amazon Gift Voucher ₹1000','Amazon gift card worth ₹1000',                     400,  30,  'Shopping',   '2025-06-30', 'ACTIVE'),
(4,  'Company Eco Merchandise', 'EcoSphere branded eco-friendly goodies bag',         100,  100, 'Merchandise','2025-12-31', 'ACTIVE'),
(5,  'Online Course Access',    'Access to any Udemy/Coursera course of your choice', 300,  40,  'Learning',   '2025-12-31', 'ACTIVE'),
(6,  'Gym Membership (1 Month)','One month free gym membership',                      350,  15,  'Wellness',   '2025-09-30', 'ACTIVE'),
(7,  'Team Lunch Sponsorship',  'Sponsor a team lunch for up to 6 people',            600,  10,  'Experience', '2025-12-31', 'ACTIVE'),
(8,  'Carbon Offset Certificate','Officially offset 1 tonne of CO2 in your name',    250,  200, 'Environment','2026-12-31', 'ACTIVE'),
(9,  'Work From Home Kit',      'Ergonomic home office essentials kit',               450,  25,  'Merchandise','2025-12-31', 'ACTIVE'),
(10, 'EV Charging Day Pass',    'Free EV charging station pass for 1 month',          180,  30,  'Environment','2025-12-31', 'ACTIVE');

-- ============================================================
-- 10. CHALLENGES
-- ============================================================
INSERT INTO challenges
  (id, title, category_id, description, xp_reward, difficulty, evidence_required,
   deadline, department_id, created_by_user, status)
VALUES
(1,  'Go Paperless for a Month',
     7, 'Avoid printing for 30 consecutive days. Use digital tools only.',
     100, 'EASY',   1, '2024-10-31', NULL, 2, 'ACTIVE'),
(2,  'Cycle to Work Challenge',
     9, 'Cycle or walk to work for at least 10 days in a month. Submit GPS/photo evidence.',
     150, 'MEDIUM', 1, '2024-10-31', NULL, 2, 'ACTIVE'),
(3,  'Zero Food Waste Week',
     8, 'Commit to zero food waste for one full week. Keep a daily log.',
     80,  'EASY',   1, '2024-11-15', NULL, 2, 'ACTIVE'),
(4,  'Plant a Tree at Home',
     6, 'Plant and care for a tree or plant at home. Submit a photo.',
     120, 'EASY',   1, '2024-12-31', NULL, 2, 'ACTIVE'),
(5,  'Switch to Renewable Energy',
     7, 'Transition your home to renewable energy or solar. Submit utility bill.',
     300, 'HARD',   1, '2025-03-31', NULL, 2, 'ACTIVE'),
(6,  'Reduce Water Usage by 20%',
     10,'Reduce your monthly water bill by at least 20%. Submit before/after bills.',
     200, 'MEDIUM', 1, '2024-11-30', NULL, 2, 'ACTIVE'),
(7,  'Organise a Carpooling Group',
     9, 'Set up and coordinate a carpool with at least 3 colleagues for 2 weeks.',
     180, 'MEDIUM', 1, '2024-12-15', NULL, 2, 'ACTIVE'),
(8,  'E-Waste Disposal Drive',
     8, 'Collect and responsibly dispose of 5 kg of e-waste at a certified centre.',
     220, 'HARD',   1, '2024-12-31', NULL, 2, 'ACTIVE');

-- ============================================================
-- 11. ESG POLICIES
-- ============================================================
INSERT INTO esg_policies
  (id, title, policy_code, category, description, owner_id,
   effective_date, review_date, expiry_date, version, status, mandatory)
VALUES
(1, 'Environmental Management Policy',
    'POL-ENV-001', 'ENVIRONMENTAL',
    'This policy outlines the organisation''s commitment to reducing environmental impact, managing carbon emissions, and achieving net-zero targets by 2040.',
    2, '2024-01-01', '2025-01-01', '2026-12-31', '2.0', 'ACTIVE', 1),
(2, 'Code of Business Ethics & Governance',
    'POL-GOV-001', 'GOVERNANCE',
    'Establishes standards for ethical conduct, anti-corruption, conflicts of interest, and whistleblower protection across the organisation.',
    1, '2023-06-01', '2024-06-01', '2026-06-30', '3.1', 'ACTIVE', 1),
(3, 'Diversity, Equity & Inclusion Policy',
    'POL-SOC-001', 'SOCIAL',
    'Promotes a diverse and inclusive workplace, prohibits discrimination, and sets targets for gender and minority representation.',
    3, '2023-09-01', '2024-09-01', '2026-09-30', '1.5', 'ACTIVE', 1),
(4, 'Supplier Sustainability Standards',
    'POL-ENV-002', 'ENVIRONMENTAL',
    'Requires all suppliers to meet minimum ESG standards including carbon disclosure, fair labour practices, and anti-deforestation commitments.',
    2, '2024-03-01', '2025-03-01', '2027-03-31', '1.0', 'ACTIVE', 1),
(5, 'Data Privacy & Cybersecurity Policy',
    'POL-GOV-002', 'GOVERNANCE',
    'Defines data protection standards, GDPR compliance obligations, and cybersecurity controls for all employees and systems.',
    5, '2023-01-01', '2024-01-01', '2026-01-31', '4.0', 'ACTIVE', 1),
(6, 'Health, Safety & Wellbeing Policy',
    'POL-SOC-002', 'SOCIAL',
    'Establishes workplace health and safety standards, mental health support frameworks, and injury prevention protocols.',
    3, '2022-07-01', '2024-07-01', '2026-07-31', '2.2', 'ACTIVE', 1);

-- ============================================================
-- 12. ESG CONFIGURATIONS
-- ============================================================
INSERT INTO esg_configurations (config_key, config_value, description) VALUES
('esg.weight.environmental',     '0.40', 'Environmental pillar weight in overall ESG score (0-1)'),
('esg.weight.social',            '0.30', 'Social pillar weight in overall ESG score (0-1)'),
('esg.weight.governance',        '0.30', 'Governance pillar weight in overall ESG score (0-1)'),
('gamification.badge_auto_award','true',  'Auto-award badges when unlock rule is satisfied'),
('gamification.evidence_required','true', 'Require proof file for CSR/challenge submissions'),
('carbon.auto_calculation',      'true',  'Auto-calculate emissions from linked ERP transactions'),
('notification.email_enabled',   'true',  'Enable outbound email notifications globally'),
('notification.in_app_enabled',  'true',  'Enable in-app notifications globally'),
('report.max_rows',              '10000', 'Maximum rows allowed in a single exported report'),
('org.name',                     'EcoSphere Corp', 'Organisation display name'),
('org.fiscal_year_start',        '01-01', 'Fiscal year start MM-DD'),
('compliance.overdue_check_day', 'MON',   'Day of week to run overdue compliance issue check');

-- ============================================================
-- 13. SAMPLE CARBON TRANSACTIONS
-- ============================================================
INSERT INTO carbon_transactions
  (reference_no, source_type, department_id, emission_factor_id,
   quantity, unit, emission_value, co2_unit, transaction_date, auto_calculated)
VALUES
('CT-A1B2C3D4', 'EXPENSE',       2,  1, 15000.000, 'kWh',    3.495000, 'kgCO2e', '2024-07-01', 1),
('CT-B2C3D4E5', 'FLEET',         5,  2, 800.000,   'litre',  2144.000, 'kgCO2e', '2024-07-03', 1),
('CT-C3D4E5F6', 'MANUFACTURING', 7,  4, 500.000,   'kg',     1010.000, 'kgCO2e', '2024-07-05', 1),
('CT-D4E5F6G7', 'PURCHASE',      6,  7, 200.000,   'kg',     183.800,  'kgCO2e', '2024-07-08', 1),
('CT-E5F6G7H8', 'EXPENSE',       10, 1, 8000.000,  'kWh',    1.864000, 'kgCO2e', '2024-07-10', 1),
('CT-F6G7H8I9', 'FLEET',         5,  3, 600.000,   'litre',  1386.000, 'kgCO2e', '2024-07-15', 1),
('CT-G7H8I9J0', 'PURCHASE',      7,  8, 150.000,   'kg',     900.000,  'kgCO2e', '2024-08-01', 1),
('CT-H8I9J0K1', 'MANUFACTURING', 7,  9, 1000.000,  'kg',     1850.000, 'kgCO2e', '2024-08-05', 1),
('CT-I9J0K1L2', 'EXPENSE',       3,  1, 3000.000,  'kWh',    0.699000, 'kgCO2e', '2024-08-10', 1),
('CT-J0K1L2M3', 'FLEET',         5,  2, 400.000,   'litre',  1072.000, 'kgCO2e', '2024-08-15', 1);

-- ============================================================
-- 14. DEPARTMENT SCORES (sample for current year)
-- ============================================================
INSERT INTO department_scores
  (department_id, period_year, period_month,
   environmental_score, social_score, governance_score, total_score, calculated_at)
VALUES
(2,  2024, 7, 72.50, 68.00, 80.00, 73.45, NOW()),
(3,  2024, 7, 60.00, 88.00, 75.00, 72.90, NOW()),
(4,  2024, 7, 55.00, 65.00, 90.00, 68.50, NOW()),
(5,  2024, 7, 65.00, 70.00, 72.00, 68.60, NOW()),
(6,  2024, 7, 58.00, 62.00, 70.00, 62.80, NOW()),
(7,  2024, 7, 50.00, 60.00, 68.00, 58.40, NOW()),
(8,  2024, 7, 90.00, 85.00, 88.00, 88.10, NOW()),
(9,  2024, 7, 65.00, 70.00, 95.00, 75.50, NOW()),
(10, 2024, 7, 70.00, 72.00, 82.00, 74.00, NOW());

-- ============================================================
-- 15. DIVERSITY METRICS (sample)
-- ============================================================
INSERT INTO diversity_metrics
  (department_id, period_year, period_quarter,
   total_employees, male_count, female_count, other_count,
   minority_count, disability_count, avg_tenure_months)
VALUES
(NULL, 2024, 3, 179, 105, 70, 4, 28, 5, 32.5),
(2,   2024, 3, 40,  28,  11, 1, 6,  1, 28.0),
(3,   2024, 3, 10,  3,   7,  0, 2,  0, 36.5),
(7,   2024, 3, 35,  22,  12, 1, 5,  2, 42.0),
(8,   2024, 3, 8,   3,   5,  0, 1,  0, 24.0);

-- ============================================================
-- 16. SAMPLE AUDIT
-- ============================================================
INSERT INTO audits
  (id, title, audit_code, category, department_id, lead_auditor_id,
   audit_date, start_date, end_date, findings, recommendations, score, status)
VALUES
(1, 'Q3 2024 Environmental Compliance Audit',
    'AUD-ENV-2024-Q3', 'ENVIRONMENTAL', 7, 5,
    '2024-09-01', '2024-09-01', '2024-09-30',
    'Manufacturing dept shows 15% above permitted emission threshold. Waste segregation needs improvement.',
    'Install real-time emission monitors. Engage a certified waste disposal partner by Nov 2024.',
    72.50, 'COMPLETED'),
(2, 'Annual Governance & Ethics Review',
    'AUD-GOV-2024-A1', 'GOVERNANCE', NULL, 5,
    '2024-10-15', '2024-10-15', NULL,
    NULL, NULL, NULL, 'IN_PROGRESS');

-- ============================================================
-- 17. SAMPLE COMPLIANCE ISSUE
-- ============================================================
INSERT INTO compliance_issues
  (title, description, severity, category, owner_id, department_id,
   due_date, overdue_flagged, status)
VALUES
('Excess Emission in Manufacturing Line 3',
 'Emission levels on Line 3 exceeded permitted threshold by 15% during Q3 audit. Immediate corrective action required.',
 'HIGH', 'ENVIRONMENTAL', 2, 7, '2024-11-30', 0, 'OPEN'),
('Supplier ESG Disclosure Not Received',
 'Three key suppliers have not submitted mandatory annual ESG disclosure forms.',
 'MEDIUM', 'GOVERNANCE', 1, 6, '2024-10-31', 0, 'IN_PROGRESS');

-- ============================================================
-- END OF SEED DATA
-- ============================================================
SELECT 'Seed data loaded successfully!' AS status;
