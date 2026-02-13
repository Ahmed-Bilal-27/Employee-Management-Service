-- Initial Data for Department Service
INSERT INTO departments (department_name, department_description, department_code, created_at)
VALUES 
('Human Resources', 'Handles employee relations and recruitment', 'HR-001', CURRENT_TIMESTAMP),
('Software Engineering', 'Core product development and coding', 'SWE-002', CURRENT_TIMESTAMP),
('Quality Assurance', 'Testing and bug reporting', 'QA-003', CURRENT_TIMESTAMP),
('DevOps', 'Cloud infrastructure and CI/CD pipelines', 'DO-004', CURRENT_TIMESTAMP);