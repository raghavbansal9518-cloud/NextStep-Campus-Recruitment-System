USE nextstep_db;

INSERT IGNORE INTO companies (name, industry, email, location, website) VALUES
('Nexis Cloud Technologies', 'Cloud & DevOps', 'careers@nexiscloud.example.com', 'Bengaluru, KA', 'https://nexiscloud.example.com'),
('Apex Financial Software', 'FinTech & Banking', 'campus@apexfin.example.com', 'Mumbai, MH', 'https://apexfin.example.com'),
('Quantum Robotics Labs', 'Embedded Systems & AI', 'recruitment@quantumrobotics.example.com', 'Hyderabad, TS', 'https://quantumrobotics.example.com');

INSERT INTO jobs (company_id, title, description, ctc_lpa, location, min_cgpa, max_backlogs, graduation_year, status)
SELECT id, 'Junior Backend Engineer', 'Build REST APIs using Java and SQL.', 12.00, 'Bengaluru, KA', 7.50, 0, 2026, 'OPEN'
FROM companies WHERE name = 'Nexis Cloud Technologies'
AND NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Junior Backend Engineer');

INSERT INTO jobs (company_id, title, description, ctc_lpa, location, min_cgpa, max_backlogs, graduation_year, status)
SELECT id, 'Software Development Associate', 'Develop financial processing and SQL modules.', 9.50, 'Mumbai, MH', 7.00, 1, 2026, 'OPEN'
FROM companies WHERE name = 'Apex Financial Software'
AND NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Software Development Associate');

INSERT INTO jobs (company_id, title, description, ctc_lpa, location, min_cgpa, max_backlogs, graduation_year, status)
SELECT id, 'Firmware & Systems Trainee', 'Build embedded controllers and telemetry tools.', 8.00, 'Hyderabad, TS', 6.50, 2, 2026, 'OPEN'
FROM companies WHERE name = 'Quantum Robotics Labs'
AND NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Firmware & Systems Trainee');

INSERT IGNORE INTO job_eligible_branches (job_id, branch_name)
SELECT id, 'Computer Science' FROM jobs WHERE title IN ('Junior Backend Engineer', 'Software Development Associate', 'Firmware & Systems Trainee')
UNION ALL
SELECT id, 'Information Technology' FROM jobs WHERE title IN ('Junior Backend Engineer', 'Software Development Associate');

INSERT IGNORE INTO job_required_skills (job_id, skill_name)
SELECT id, 'Java' FROM jobs WHERE title IN ('Junior Backend Engineer', 'Software Development Associate', 'Firmware & Systems Trainee')
UNION ALL
SELECT id, 'SQL' FROM jobs WHERE title IN ('Junior Backend Engineer', 'Software Development Associate');
