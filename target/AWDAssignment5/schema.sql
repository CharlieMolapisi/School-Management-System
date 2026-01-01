-- ============================================================
-- PRIMARY SCHOOL ADMINISTRATION SYSTEM - DATABASE SCHEMA
-- MySQL Database Schema
-- ============================================================

-- Create Database
CREATE DATABASE IF NOT EXISTS awdassignment_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE awdassignment_db;

-- ============================================================
-- TABLE: users
-- Stores all system users (Admin, Teachers, Parents)
-- ============================================================
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'TEACHER', 'PARENT') NOT NULL DEFAULT 'PARENT',
    is_active BOOLEAN DEFAULT TRUE,
    last_login TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_email (email),
    INDEX idx_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- TABLE: teachers
-- Stores teacher-specific information
-- ============================================================
CREATE TABLE IF NOT EXISTS teachers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    employee_id VARCHAR(50) UNIQUE,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    gender ENUM('Male', 'Female', 'Other') NOT NULL,
    dob DATE NOT NULL,
    contact_no VARCHAR(20),
    address TEXT,
    qualification VARCHAR(100),
    specialization VARCHAR(100),
    hire_date DATE NOT NULL,
    status ENUM('Active', 'Inactive', 'On Leave') DEFAULT 'Active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_employee_id (employee_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- TABLE: subjects
-- Stores all subjects taught in the school
-- ============================================================
CREATE TABLE IF NOT EXISTS subjects (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    code VARCHAR(20) UNIQUE,
    description TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_code (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- TABLE: classes
-- Stores class/grade information
-- ============================================================
CREATE TABLE IF NOT EXISTS classes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    grade_level INT NOT NULL,
    section VARCHAR(10),
    teacher_id INT,
    room_number VARCHAR(20),
    capacity INT DEFAULT 30,
    academic_year VARCHAR(20) NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (teacher_id) REFERENCES teachers(id) ON DELETE SET NULL,
    INDEX idx_grade_level (grade_level),
    INDEX idx_academic_year (academic_year)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- TABLE: students
-- Stores student information
-- ============================================================
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    birth_certificate_no VARCHAR(50) UNIQUE,
    gender ENUM('Male', 'Female', 'Other') NOT NULL,
    dob DATE NOT NULL,
    address TEXT,
    guardian_name VARCHAR(100) NOT NULL,
    guardian_contact_no VARCHAR(20) NOT NULL,
    guardian_email VARCHAR(100),
    registration_date DATE NOT NULL DEFAULT (CURRENT_DATE),
    status ENUM('Active', 'Inactive', 'Graduated', 'Transferred') DEFAULT 'Active',
    class_id INT,
    notes TEXT,
    user_id INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (class_id) REFERENCES classes(id) ON DELETE SET NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_birth_cert (birth_certificate_no),
    INDEX idx_status (status),
    INDEX idx_class (class_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- TABLE: enrollments
-- Stores student enrollments in classes
-- ============================================================
CREATE TABLE IF NOT EXISTS enrollments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    class_id INT NOT NULL,
    enrollment_date DATE NOT NULL DEFAULT (CURRENT_DATE),
    status ENUM('Active', 'Completed', 'Dropped') DEFAULT 'Active',
    academic_year VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (class_id) REFERENCES classes(id) ON DELETE CASCADE,
    UNIQUE KEY unique_enrollment (student_id, class_id, academic_year),
    INDEX idx_student (student_id),
    INDEX idx_class (class_id),
    INDEX idx_academic_year (academic_year)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- TABLE: student_subject_grades
-- Stores grades for students in specific subjects
-- ============================================================
CREATE TABLE IF NOT EXISTS student_subject_grades (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    subject_id INT NOT NULL,
    class_id INT NOT NULL,
    assessment_type ENUM('Quiz', 'Test', 'Exam', 'Assignment', 'Project') NOT NULL,
    assessment_name VARCHAR(100),
    marks_obtained DECIMAL(5,2) NOT NULL,
    total_marks DECIMAL(5,2) NOT NULL,
    percentage DECIMAL(5,2) GENERATED ALWAYS AS ((marks_obtained / total_marks) * 100) STORED,
    grade VARCHAR(2),
    assessment_date DATE NOT NULL,
    remarks TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (subject_id) REFERENCES subjects(id) ON DELETE CASCADE,
    FOREIGN KEY (class_id) REFERENCES classes(id) ON DELETE CASCADE,
    INDEX idx_student (student_id),
    INDEX idx_subject (subject_id),
    INDEX idx_assessment_date (assessment_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- TABLE: remember_me_tokens
-- Stores "Remember Me" authentication tokens
-- ============================================================
CREATE TABLE IF NOT EXISTS remember_me_tokens (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    token VARCHAR(255) NOT NULL UNIQUE,
    expires_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_token (token),
    INDEX idx_user (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- TABLE: audit_logs
-- Stores system audit trail
-- ============================================================
CREATE TABLE IF NOT EXISTS audit_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    action VARCHAR(100) NOT NULL,
    entity_type VARCHAR(50),
    entity_id INT,
    details TEXT,
    ip_address VARCHAR(45),
    user_agent TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_user (user_id),
    INDEX idx_action (action),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- INSERT SAMPLE DATA
-- ============================================================

-- Insert Admin User (password: admin123)
INSERT INTO users (full_name, email, password_hash, role) VALUES
('System Administrator', 'admin@school.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN');

-- Insert Sample Teacher User (password: teacher123)
INSERT INTO users (full_name, email, password_hash, role) VALUES
('John Smith', 'teacher@school.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'TEACHER');

-- Insert Sample Parent User (password: parent123)
INSERT INTO users (full_name, email, password_hash, role) VALUES
('Mary Johnson', 'parent@school.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'PARENT');

-- Insert Sample Teacher
INSERT INTO teachers (user_id, employee_id, first_name, last_name, gender, dob, contact_no, address, qualification, specialization, hire_date) VALUES
(2, 'TCH001', 'John', 'Smith', 'Male', '1985-05-15', '+1234567890', '123 Teacher St', 'Bachelor of Education', 'Mathematics', '2020-01-15');

-- Insert Sample Subjects
INSERT INTO subjects (name, code, description) VALUES
('Mathematics', 'MATH101', 'Basic Mathematics'),
('English', 'ENG101', 'English Language and Literature'),
('Science', 'SCI101', 'General Science'),
('Social Studies', 'SOC101', 'Social Studies and History'),
('Physical Education', 'PE101', 'Physical Education and Sports');

-- Insert Sample Classes
INSERT INTO classes (name, grade_level, section, teacher_id, room_number, capacity, academic_year) VALUES
('Grade 1-A', 1, 'A', 1, 'R101', 30, '2024-2025'),
('Grade 2-A', 2, 'A', 1, 'R102', 30, '2024-2025'),
('Grade 3-A', 3, 'A', 1, 'R103', 30, '2024-2025');

-- Insert Sample Students
INSERT INTO students (first_name, last_name, birth_certificate_no, gender, dob, address, guardian_name, guardian_contact_no, guardian_email, class_id, user_id) VALUES
('Alice', 'Johnson', 'BC001', 'Female', '2016-03-20', '456 Student Ave', 'Mary Johnson', '+1234567891', 'parent@school.local', 1, 3),
('Bob', 'Williams', 'BC002', 'Male', '2015-07-10', '789 Student Blvd', 'Robert Williams', '+1234567892', 'robert@example.com', 2, NULL),
('Charlie', 'Brown', 'BC003', 'Male', '2014-11-05', '321 Student Rd', 'Sarah Brown', '+1234567893', 'sarah@example.com', 3, NULL);

-- Insert Sample Enrollments
INSERT INTO enrollments (student_id, class_id, academic_year) VALUES
(1, 1, '2024-2025'),
(2, 2, '2024-2025'),
(3, 3, '2024-2025');

-- Insert Sample Grades
INSERT INTO student_subject_grades (student_id, subject_id, class_id, assessment_type, assessment_name, marks_obtained, total_marks, grade, assessment_date) VALUES
(1, 1, 1, 'Test', 'Mid-Term Math Test', 85, 100, 'A', '2024-10-15'),
(1, 2, 1, 'Test', 'Mid-Term English Test', 78, 100, 'B', '2024-10-16'),
(2, 1, 2, 'Test', 'Mid-Term Math Test', 92, 100, 'A', '2024-10-15'),
(3, 1, 3, 'Test', 'Mid-Term Math Test', 88, 100, 'A', '2024-10-15');

-- ============================================================
-- END OF SCHEMA
-- ============================================================

-- ============================================================
-- EXTRA DATA
-- ============================================================

USE awdassignment_db;

-- ============================================================
-- EXTRA USERS (ADMINS, TEACHERS, PARENTS)
-- Password hash reused from your script (bcrypt "admin123")
-- ============================================================

INSERT INTO users (full_name, email, password_hash, role) VALUES
('Head Administrator', 'headadmin@school.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN'),
('Alice Mpho', 'alice.mpho@school.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'TEACHER'),
('Brian Dube', 'brian.dube@school.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'TEACHER'),
('Lerato Molefe', 'lerato.molefe@school.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'TEACHER'),
('Parent - Peter Brown', 'peter.brown@school.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'PARENT'),
('Parent - Naledi Nare', 'naledi.nare@school.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'PARENT'),
('Parent - Joshua Lee', 'joshua.lee@school.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'PARENT'),
('Parent - Amina Yusuf', 'amina.yusuf@school.local', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'PARENT');

-- ============================================================
-- EXTRA TEACHERS
-- ============================================================

INSERT INTO teachers (
    user_id, employee_id, first_name, last_name, gender, dob,
    contact_no, address, qualification, specialization, hire_date, status
) VALUES
(
    (SELECT id FROM users WHERE email = 'alice.mpho@school.local'),
    'TCH002', 'Alice', 'Mpho', 'Female', '1988-02-10',
    '+26771111111', 'Plot 45, Village A', 'B.Ed Primary', 'English', '2021-01-10', 'Active'
),
(
    (SELECT id FROM users WHERE email = 'brian.dube@school.local'),
    'TCH003', 'Brian', 'Dube', 'Male', '1983-09-25',
    '+26772222222', 'Plot 89, Village B', 'BSc Education', 'Science', '2019-08-01', 'Active'
),
(
    (SELECT id FROM users WHERE email = 'lerato.molefe@school.local'),
    'TCH004', 'Lerato', 'Molefe', 'Female', '1990-06-17',
    '+26773333333', 'Plot 101, Village C', 'B.Ed Mathematics', 'Mathematics', '2022-03-15', 'Active'
);

-- ============================================================
-- EXTRA SUBJECTS
-- ============================================================

INSERT INTO subjects (name, code, description) VALUES
('Computer Studies', 'CS101', 'Basic computer literacy and ICT skills'),
('Art and Craft', 'ART101', 'Creative art and craft activities'),
('Music', 'MUS101', 'Introductory music and rhythm'),
('Setswana', 'STW101', 'Local language: Setswana');

-- ============================================================
-- EXTRA CLASSES
-- Use existing teachers + new ones
-- ============================================================

INSERT INTO classes (
    name, grade_level, section, teacher_id, room_number, capacity, academic_year, is_active
) VALUES
(
    'Grade 1-B', 1, 'B',
    (SELECT t.id FROM teachers t JOIN users u ON t.user_id = u.id WHERE u.email='alice.mpho@school.local'),
    'R104', 30, '2024-2025', TRUE
),
(
    'Grade 2-B', 2, 'B',
    (SELECT t.id FROM teachers t JOIN users u ON t.user_id = u.id WHERE u.email='brian.dube@school.local'),
    'R105', 30, '2024-2025', TRUE
),
(
    'Grade 3-B', 3, 'B',
    (SELECT t.id FROM teachers t JOIN users u ON t.user_id = u.id WHERE u.email='lerato.molefe@school.local'),
    'R106', 30, '2024-2025', TRUE
),
(
    'Grade 1-C', 1, 'C',
    (SELECT t.id FROM teachers t JOIN users u ON t.user_id = u.id WHERE u.email='teacher@school.local'),
    'R107', 30, '2024-2025', TRUE
);


-- ============================================================
-- EXTRA STUDENTS
-- Some linked to parent users, some without user accounts
-- ============================================================

INSERT INTO students (
    first_name, last_name, birth_certificate_no, gender, dob, address,
    guardian_name, guardian_contact_no, guardian_email,
    registration_date, status, class_id, notes, user_id
) VALUES
(
    'Daniel', 'Brown', 'BC004', 'Male', '2016-01-12', 'Street 12, Village A',
    'Peter Brown', '+26774444444', 'peter.brown@school.local',
    '2024-01-10', 'Active',
    (SELECT id FROM classes WHERE name='Grade 1-B' LIMIT 1),
    'Very active in class.', (SELECT id FROM users WHERE email='peter.brown@school.local')
),
(
    'Emily', 'Brown', 'BC005', 'Female', '2015-05-30', 'Street 12, Village A',
    'Peter Brown', '+26774444444', 'peter.brown@school.local',
    '2024-01-10', 'Active',
    (SELECT id FROM classes WHERE name='Grade 2-B' LIMIT 1),
    'Loves reading.', (SELECT id FROM users WHERE email='peter.brown@school.local')
),
(
    'Naledi', 'Nare', 'BC006', 'Female', '2016-07-21', 'House 9, Village B',
    'Naledi Nare', '+26775555555', 'naledi.nare@school.local',
    '2024-02-11', 'Active',
    (SELECT id FROM classes WHERE name='Grade 1-A' LIMIT 1),
    'Shy but hardworking.', (SELECT id FROM users WHERE email='naledi.nare@school.local')
),
(
    'Joshua', 'Lee', 'BC007', 'Male', '2015-11-02', 'Flat 3, Village C',
    'Joshua Lee', '+26776666666', 'joshua.lee@school.local',
    '2024-02-12', 'Active',
    (SELECT id FROM classes WHERE name='Grade 3-A' LIMIT 1),
    'Excels in mathematics.', (SELECT id FROM users WHERE email='joshua.lee@school.local')
),
(
    'Amina', 'Yusuf', 'BC008', 'Female', '2014-09-18', 'House 23, Village D',
    'Amina Yusuf', '+26777777777', 'amina.yusuf@school.local',
    '2024-02-15', 'Active',
    (SELECT id FROM classes WHERE name='Grade 3-B' LIMIT 1),
    'Strong in science subjects.', (SELECT id FROM users WHERE email='amina.yusuf@school.local')
),
(
    'Kabelo', 'Moagi', 'BC009', 'Male', '2016-04-03', 'Plot 45, Village E',
    'Thabo Moagi', '+26778888888', 'thabo.moagi@example.com',
    '2024-02-20', 'Active',
    (SELECT id FROM classes WHERE name='Grade 1-C' LIMIT 1),
    'New transfer student.', NULL
),
(
    'Leano', 'Sebego', 'BC010', 'Male', '2015-12-25', 'Plot 18, Village F',
    'Keitumetse Sebego', '+26779999999', 'keitumetse@example.com',
    '2024-03-01', 'Active',
    (SELECT id FROM classes WHERE name='Grade 2-A' LIMIT 1),
    'Enjoys sports.', NULL
),
(
    'Palesa', 'Kgosi', 'BC011', 'Female', '2016-08-09', 'House 2, Village G',
    'Otsile Kgosi', '+26770000001', 'otsile@example.com',
    '2024-03-01', 'Active',
    (SELECT id FROM classes WHERE name='Grade 1-B' LIMIT 1),
    'Good in English.', NULL
),
(
    'Thato', 'Mabena', 'BC012', 'Male', '2015-02-19', 'House 10, Village H',
    'Mpho Mabena', '+26770000002', 'mpho@example.com',
    '2024-03-05', 'Active',
    (SELECT id FROM classes WHERE name='Grade 2-B' LIMIT 1),
    'Needs help in reading.', NULL
),
(
    'Reitumetse', 'Kgomotso', 'BC013', 'Female', '2014-10-30', 'House 33, Village I',
    'Kgomotso Nare', '+26770000003', 'kgomotso@example.com',
    '2024-03-10', 'Active',
    (SELECT id FROM classes WHERE name='Grade 3-B' LIMIT 1),
    'Top performer candidate.', NULL
);

-- ============================================================
-- EXTRA ENROLLMENTS
-- (Ensuring student-class-year combinations)
-- ============================================================

INSERT INTO enrollments (student_id, class_id, academic_year, status, enrollment_date)
SELECT s.id, c.id, '2024-2025', 'Active', '2024-01-10'
FROM students s
JOIN classes c ON c.name = 'Grade 1-B'
WHERE s.birth_certificate_no IN ('BC004','BC010','BC011')
ON DUPLICATE KEY UPDATE status = VALUES(status);

INSERT INTO enrollments (student_id, class_id, academic_year, status, enrollment_date)
SELECT s.id, c.id, '2024-2025', 'Active', '2024-01-10'
FROM students s
JOIN classes c ON c.name = 'Grade 2-B'
WHERE s.birth_certificate_no IN ('BC005','BC012')
ON DUPLICATE KEY UPDATE status = VALUES(status);

INSERT INTO enrollments (student_id, class_id, academic_year, status, enrollment_date)
SELECT s.id, c.id, '2024-2025', 'Active', '2024-02-15'
FROM students s
JOIN classes c ON c.name = 'Grade 3-B'
WHERE s.birth_certificate_no IN ('BC008','BC013')
ON DUPLICATE KEY UPDATE status = VALUES(status);

INSERT INTO enrollments (student_id, class_id, academic_year, status, enrollment_date)
SELECT s.id, c.id, '2024-2025', 'Active', '2024-02-11'
FROM students s
JOIN classes c ON c.name = 'Grade 1-A'
WHERE s.birth_certificate_no = 'BC006'
ON DUPLICATE KEY UPDATE status = VALUES(status);

INSERT INTO enrollments (student_id, class_id, academic_year, status, enrollment_date)
SELECT s.id, c.id, '2024-2025', 'Active', '2024-02-12'
FROM students s
JOIN classes c ON c.name = 'Grade 3-A'
WHERE s.birth_certificate_no = 'BC007'
ON DUPLICATE KEY UPDATE status = VALUES(status);

-- ============================================================
-- EXTRA GRADES (useful for "Top 5" and progress pages)
-- ============================================================

-- Helper: Math, English, Science IDs
-- (You can adjust these if codes differ)
--  MATH101, ENG101, SCI101
INSERT INTO student_subject_grades (
    student_id, subject_id, class_id,
    assessment_type, assessment_name,
    marks_obtained, total_marks, grade,
    assessment_date, remarks
)
-- Daniel Brown (BC004) - Grade 1-B
SELECT s.id,
       sub.id,
       c.id,
       'Test',
       CONCAT('Term 1 ', sub.name, ' Test'),
       CASE sub.code
           WHEN 'MATH101' THEN 78
           WHEN 'ENG101'  THEN 82
           WHEN 'SCI101'  THEN 75
           ELSE 70
       END AS marks_obtained,
       100,
       CASE sub.code
           WHEN 'MATH101' THEN 'B'
           WHEN 'ENG101'  THEN 'A'
           WHEN 'SCI101'  THEN 'B'
           ELSE 'C'
       END AS grade,
       '2024-03-20',
       'Good performance'
FROM students s
JOIN classes c ON c.name = 'Grade 1-B'
JOIN subjects sub ON sub.code IN ('MATH101', 'ENG101', 'SCI101')
WHERE s.birth_certificate_no = 'BC004';

-- Emily Brown (BC005) - Grade 2-B
INSERT INTO student_subject_grades (
    student_id, subject_id, class_id,
    assessment_type, assessment_name,
    marks_obtained, total_marks, grade,
    assessment_date, remarks
)
SELECT s.id,
       sub.id,
       c.id,
       'Test',
       CONCAT('Term 1 ', sub.name, ' Test'),
       CASE sub.code
           WHEN 'MATH101' THEN 91
           WHEN 'ENG101'  THEN 88
           WHEN 'SCI101'  THEN 85
           ELSE 80
       END AS marks_obtained,
       100,
       CASE sub.code
           WHEN 'MATH101' THEN 'A'
           WHEN 'ENG101'  THEN 'A'
           WHEN 'SCI101'  THEN 'A'
           ELSE 'B'
       END AS grade,
       '2024-03-21',
       'Excellent performance'
FROM students s
JOIN classes c ON c.name = 'Grade 2-B'
JOIN subjects sub ON sub.code IN ('MATH101', 'ENG101', 'SCI101')
WHERE s.birth_certificate_no = 'BC005';

-- Amina Yusuf (BC008) - Grade 3-B
INSERT INTO student_subject_grades (
    student_id, subject_id, class_id,
    assessment_type, assessment_name,
    marks_obtained, total_marks, grade,
    assessment_date, remarks
)
SELECT s.id,
       sub.id,
       c.id,
       'Test',
       CONCAT('Mid-Term ', sub.name, ' Test'),
       CASE sub.code
           WHEN 'MATH101' THEN 88
           WHEN 'ENG101'  THEN 76
           WHEN 'SCI101'  THEN 92
           ELSE 79
       END AS marks_obtained,
       100,
       CASE sub.code
           WHEN 'MATH101' THEN 'A'
           WHEN 'ENG101'  THEN 'B'
           WHEN 'SCI101'  THEN 'A'
           ELSE 'B'
       END AS grade,
       '2024-04-10',
       'Strong science performance'
FROM students s
JOIN classes c ON c.name = 'Grade 3-B'
JOIN subjects sub ON sub.code IN ('MATH101', 'ENG101', 'SCI101')
WHERE s.birth_certificate_no = 'BC008';

-- Reitumetse Kgomotso (BC013) - strong all-rounder
INSERT INTO student_subject_grades (
    student_id, subject_id, class_id,
    assessment_type, assessment_name,
    marks_obtained, total_marks, grade,
    assessment_date, remarks
)
SELECT s.id,
       sub.id,
       c.id,
       'Exam',
       CONCAT('Final ', sub.name, ' Exam'),
       CASE sub.code
           WHEN 'MATH101' THEN 95
           WHEN 'ENG101'  THEN 93
           WHEN 'SCI101'  THEN 90
           ELSE 88
       END AS marks_obtained,
       100,
       'A',
       '2024-11-05',
       'Top performer'
FROM students s
JOIN classes c ON c.name = 'Grade 3-B'
JOIN subjects sub ON sub.code IN ('MATH101', 'ENG101', 'SCI101')
WHERE s.birth_certificate_no = 'BC013';
