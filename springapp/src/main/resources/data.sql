-- Insert Departments
INSERT INTO department (department_name, contact_email, contact_phone) VALUES
('IT Support', 'it.support@company.com', '123-456-7890'),
('Human Resources', 'hr@company.com', '123-456-7891'),
('Finance', 'finance@company.com', '123-456-7892'),
('Operations', 'operations@company.com', '123-456-7893');

-- Insert Users
INSERT INTO user (username, email, password, role, phone_number, department_id) VALUES
('admin', 'admin@company.com', 'admin123', 'ADMIN', '555-0001', 1),
('john.doe', 'john.doe@company.com', 'password123', 'USER', '555-0002', 2),
('jane.smith', 'jane.smith@company.com', 'password123', 'USER', '555-0003', 3),
('mike.wilson', 'mike.wilson@company.com', 'password123', 'STAFF', '555-0004', 1),
('sarah.johnson', 'sarah.johnson@company.com', 'password123', 'USER', '555-0005', 4);

-- Insert Grievance Categories
INSERT INTO grievance_category (category_name, description, department_id) VALUES
('Technical Issues', 'Hardware and software related problems', 1),
('Workplace Harassment', 'Issues related to workplace behavior', 2),
('Payroll Issues', 'Salary and benefits related concerns', 3),
('Facility Management', 'Office facilities and maintenance issues', 4),
('Policy Violations', 'Company policy related grievances', 2);

-- Insert Grievances
INSERT INTO grievance (title, description, priority, status, created_at, updated_at, complainant_id, category_id) VALUES
('Computer not working', 'My computer crashes frequently and affects productivity', 'HIGH', 'OPEN', '2024-01-15 09:00:00', '2024-01-15 09:00:00', 2, 1),
('Inappropriate behavior', 'Colleague making inappropriate comments', 'MEDIUM', 'IN_PROGRESS', '2024-01-16 10:30:00', '2024-01-17 14:20:00', 3, 2),
('Salary discrepancy', 'My salary calculation seems incorrect this month', 'HIGH', 'OPEN', '2024-01-17 11:15:00', '2024-01-17 11:15:00', 5, 3),
('Air conditioning not working', 'Office temperature is too high, AC needs repair', 'LOW', 'RESOLVED', '2024-01-18 08:45:00', '2024-01-19 16:30:00', 2, 4);

-- Insert Comments
INSERT INTO comment (content, is_internal, created_at, grievance_id, user_id) VALUES
('We have received your complaint and will investigate immediately', false, '2024-01-15 10:00:00', 1, 1),
('IT team has been notified about the hardware issue', true, '2024-01-15 10:30:00', 1, 4),
('HR department is looking into this matter seriously', false, '2024-01-16 15:00:00', 2, 1),
('We are reviewing the payroll records for this month', false, '2024-01-17 12:00:00', 3, 1),
('Maintenance team has fixed the AC unit', false, '2024-01-19 16:00:00', 4, 1);