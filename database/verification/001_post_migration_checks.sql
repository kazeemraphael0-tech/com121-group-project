USE student_management_db;

SHOW TABLES;

SELECT 'academic_sessions' AS table_name, COUNT(*) AS row_count FROM academic_sessions
UNION ALL SELECT 'courses', COUNT(*) FROM courses
UNION ALL SELECT 'course_registrations', COUNT(*) FROM course_registrations
UNION ALL SELECT 'attendance', COUNT(*) FROM attendance
UNION ALL SELECT 'grading_rules', COUNT(*) FROM grading_rules
UNION ALL SELECT 'results', COUNT(*) FROM results
UNION ALL SELECT 'application_settings', COUNT(*) FROM application_settings
UNION ALL SELECT 'activity_logs', COUNT(*) FROM activity_logs;

SELECT grade_code, minimum_score, maximum_score, grade_point
FROM grading_rules
ORDER BY minimum_score DESC;

SELECT setting_key, setting_value
FROM application_settings
ORDER BY setting_key;

-- Confirm the original records are still present.
SELECT COUNT(*) AS students_after_migration FROM students;
SELECT COUNT(*) AS departments_after_migration FROM departments;
SELECT COUNT(*) AS users_after_migration FROM users;
