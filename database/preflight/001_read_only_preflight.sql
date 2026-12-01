-- Run this read-only preflight before migration 001.
USE student_management_db;

SELECT DATABASE() AS selected_database, VERSION() AS database_version;
SHOW TABLES;

SELECT 'departments' AS table_name, COUNT(*) AS row_count FROM departments
UNION ALL
SELECT 'students', COUNT(*) FROM students
UNION ALL
SELECT 'users', COUNT(*) FROM users;

SHOW CREATE TABLE departments;
SHOW CREATE TABLE students;
SHOW CREATE TABLE users;

-- Check for existing table-name collisions before applying the additive migration.
SELECT table_name
FROM information_schema.tables
WHERE table_schema = DATABASE()
  AND table_name IN (
    'academic_sessions','courses','course_registrations','attendance',
    'grading_rules','results','application_settings','activity_logs'
  );
