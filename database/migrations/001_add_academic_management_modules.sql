-- CampusFlow additive database migration 001
-- Target: MariaDB 10.4.x / database: student_management_db
-- Safe policy: creates new module tables only. Does not drop, truncate, or rewrite
-- existing departments, students, or users tables.
-- Review and run manually in phpMyAdmin after taking a database backup.

SET NAMES utf8mb4;
SET time_zone = '+01:00';

CREATE TABLE IF NOT EXISTS academic_sessions (
    session_id INT NOT NULL AUTO_INCREMENT,
    session_name VARCHAR(30) NOT NULL,
    start_date DATE NULL,
    end_date DATE NULL,
    is_current TINYINT(1) NOT NULL DEFAULT 0,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (session_id),
    UNIQUE KEY uq_academic_session_name (session_name),
    KEY idx_academic_session_current (is_current)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS courses (
    course_id INT NOT NULL AUTO_INCREMENT,
    course_code VARCHAR(20) NOT NULL,
    course_title VARCHAR(150) NOT NULL,
    credit_units TINYINT UNSIGNED NOT NULL DEFAULT 2,
    department_id INT NOT NULL,
    level INT NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (course_id),
    UNIQUE KEY uq_courses_course_code (course_code),
    KEY idx_courses_department_level (department_id, level),
    CONSTRAINT fk_courses_department
      FOREIGN KEY (department_id) REFERENCES departments(department_id)
      ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_courses_level CHECK (level IN (1, 2)),
    CONSTRAINT chk_courses_credit_units CHECK (credit_units BETWEEN 1 AND 10)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS course_registrations (
    registration_id BIGINT NOT NULL AUTO_INCREMENT,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    session_id INT NOT NULL,
    semester TINYINT UNSIGNED NOT NULL,
    registered_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (registration_id),
    UNIQUE KEY uq_registration_student_course_term
      (student_id, course_id, session_id, semester),
    KEY idx_registration_course_term (course_id, session_id, semester),
    KEY idx_registration_student_term (student_id, session_id, semester),
    CONSTRAINT fk_registration_student
      FOREIGN KEY (student_id) REFERENCES students(student_id)
      ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_registration_course
      FOREIGN KEY (course_id) REFERENCES courses(course_id)
      ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_registration_session
      FOREIGN KEY (session_id) REFERENCES academic_sessions(session_id)
      ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_registration_semester CHECK (semester IN (1, 2))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS attendance (
    attendance_id BIGINT NOT NULL AUTO_INCREMENT,
    registration_id BIGINT NOT NULL,
    attendance_date DATE NOT NULL,
    attendance_status ENUM('PRESENT','ABSENT','LATE','EXCUSED') NOT NULL,
    note VARCHAR(255) NULL,
    recorded_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NULL DEFAULT NULL,
    PRIMARY KEY (attendance_id),
    UNIQUE KEY uq_attendance_registration_date (registration_id, attendance_date),
    KEY idx_attendance_date_status (attendance_date, attendance_status),
    CONSTRAINT fk_attendance_registration
      FOREIGN KEY (registration_id) REFERENCES course_registrations(registration_id)
      ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS grading_rules (
    grading_rule_id INT NOT NULL AUTO_INCREMENT,
    grade_code VARCHAR(5) NOT NULL,
    minimum_score DECIMAL(5,2) NOT NULL,
    maximum_score DECIMAL(5,2) NOT NULL,
    grade_point DECIMAL(4,2) NOT NULL,
    description VARCHAR(80) NULL,
    is_enabled TINYINT(1) NOT NULL DEFAULT 1,
    PRIMARY KEY (grading_rule_id),
    UNIQUE KEY uq_grading_rule_code (grade_code),
    KEY idx_grading_rule_range (minimum_score, maximum_score),
    CONSTRAINT chk_grading_rule_score CHECK
      (minimum_score >= 0 AND maximum_score <= 100 AND minimum_score <= maximum_score),
    CONSTRAINT chk_grading_rule_point CHECK (grade_point BETWEEN 0 AND 4)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS results (
    result_id BIGINT NOT NULL AUTO_INCREMENT,
    registration_id BIGINT NOT NULL,
    ca_score DECIMAL(6,2) NULL,
    exam_score DECIMAL(6,2) NULL,
    total_score DECIMAL(6,2) NULL,
    grade_code VARCHAR(5) NULL,
    grade_point DECIMAL(4,2) NULL,
    result_status ENUM('DRAFT','PUBLISHED','WITHHELD') NOT NULL DEFAULT 'DRAFT',
    entered_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NULL DEFAULT NULL,
    PRIMARY KEY (result_id),
    UNIQUE KEY uq_result_registration (registration_id),
    KEY idx_results_grade (grade_code),
    KEY idx_results_status (result_status),
    CONSTRAINT fk_results_registration
      FOREIGN KEY (registration_id) REFERENCES course_registrations(registration_id)
      ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_results_ca CHECK (ca_score IS NULL OR ca_score >= 0),
    CONSTRAINT chk_results_exam CHECK (exam_score IS NULL OR exam_score >= 0),
    CONSTRAINT chk_results_total CHECK (total_score IS NULL OR total_score BETWEEN 0 AND 100),
    CONSTRAINT chk_results_point CHECK (grade_point IS NULL OR grade_point BETWEEN 0 AND 4)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS application_settings (
    setting_id INT NOT NULL AUTO_INCREMENT,
    setting_key VARCHAR(80) NOT NULL,
    setting_value TEXT NULL,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
      ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (setting_id),
    UNIQUE KEY uq_application_setting_key (setting_key)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS activity_logs (
    activity_id BIGINT NOT NULL AUTO_INCREMENT,
    actor_username VARCHAR(80) NOT NULL,
    action_type VARCHAR(50) NOT NULL,
    entity_type VARCHAR(50) NOT NULL,
    entity_id VARCHAR(80) NULL,
    description VARCHAR(255) NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (activity_id),
    KEY idx_activity_created (created_at),
    KEY idx_activity_entity (entity_type, entity_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Seed the proposed YABATECH 4.0 grading scale only when no rule rows exist.
-- These are editable proposed defaults; do not enable result entry until CA and
-- exam maximum scores have been approved and configured by the institution.
INSERT INTO grading_rules
    (grade_code, minimum_score, maximum_score, grade_point, description)
SELECT 'A1',75,100,4.00,'Distinction'
WHERE NOT EXISTS (SELECT 1 FROM grading_rules);
INSERT INTO grading_rules
    (grade_code, minimum_score, maximum_score, grade_point, description)
SELECT 'A2',70,74.99,3.50,'Very good'
WHERE NOT EXISTS (SELECT 1 FROM grading_rules WHERE grade_code='A2');
INSERT INTO grading_rules
    (grade_code, minimum_score, maximum_score, grade_point, description)
SELECT 'B1',65,69.99,3.25,'Good'
WHERE NOT EXISTS (SELECT 1 FROM grading_rules WHERE grade_code='B1');
INSERT INTO grading_rules
    (grade_code, minimum_score, maximum_score, grade_point, description)
SELECT 'B2',60,64.99,3.00,'Good'
WHERE NOT EXISTS (SELECT 1 FROM grading_rules WHERE grade_code='B2');
INSERT INTO grading_rules
    (grade_code, minimum_score, maximum_score, grade_point, description)
SELECT 'C1',55,59.99,2.75,'Credit'
WHERE NOT EXISTS (SELECT 1 FROM grading_rules WHERE grade_code='C1');
INSERT INTO grading_rules
    (grade_code, minimum_score, maximum_score, grade_point, description)
SELECT 'C2',50,54.99,2.50,'Credit'
WHERE NOT EXISTS (SELECT 1 FROM grading_rules WHERE grade_code='C2');
INSERT INTO grading_rules
    (grade_code, minimum_score, maximum_score, grade_point, description)
SELECT 'D1',45,49.99,2.25,'Pass'
WHERE NOT EXISTS (SELECT 1 FROM grading_rules WHERE grade_code='D1');
INSERT INTO grading_rules
    (grade_code, minimum_score, maximum_score, grade_point, description)
SELECT 'D2',40,44.99,2.00,'Pass'
WHERE NOT EXISTS (SELECT 1 FROM grading_rules WHERE grade_code='D2');
INSERT INTO grading_rules
    (grade_code, minimum_score, maximum_score, grade_point, description)
SELECT 'F',0,39.99,0.00,'Fail'
WHERE NOT EXISTS (SELECT 1 FROM grading_rules WHERE grade_code='F');

INSERT INTO application_settings (setting_key, setting_value)
SELECT 'institution_name', 'Yaba College of Technology'
WHERE NOT EXISTS (SELECT 1 FROM application_settings WHERE setting_key='institution_name');
INSERT INTO application_settings (setting_key, setting_value)
SELECT 'timezone', 'Africa/Lagos'
WHERE NOT EXISTS (SELECT 1 FROM application_settings WHERE setting_key='timezone');
INSERT INTO application_settings (setting_key, setting_value)
SELECT 'ca_max_score', NULL
WHERE NOT EXISTS (SELECT 1 FROM application_settings WHERE setting_key='ca_max_score');
INSERT INTO application_settings (setting_key, setting_value)
SELECT 'exam_max_score', NULL
WHERE NOT EXISTS (SELECT 1 FROM application_settings WHERE setting_key='exam_max_score');
INSERT INTO application_settings (setting_key, setting_value)
SELECT 'results_enabled', 'false'
WHERE NOT EXISTS (SELECT 1 FROM application_settings WHERE setting_key='results_enabled');
