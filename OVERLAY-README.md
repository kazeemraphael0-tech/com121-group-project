# CampusFlow academic operations overlay

This is an additive overlay for the uploaded CampusFlow project. It adds student CRUD screens, course registration, attendance, result entry with an explicit configuration gate, live database reports and CSV export, academic-session/grading settings, and administrator profile management.

## Before applying
1. Back up `student_management_db` and the project folder.
2. Confirm migration `001_add_academic_management_modules.sql` has already been imported. It creates courses, course registrations, sessions, attendance, grading rules, results, application settings and activity logs.
3. Import `database/migrations/002_admin_profiles.sql` through phpMyAdmin. It only adds the `admin_profiles` table and preserves existing `users` rows.
4. Extract this overlay ZIP into the existing project root and allow replacement only for paths listed in `MANIFEST.md`.
5. Run `mvn clean test` (or the Maven executable bundled with IntelliJ) and then run the application.

## Important behavior and limitations
- `spring.jpa.hibernate.ddl-auto=none` remains unchanged. No migration runs automatically.
- Result entry remains disabled until an administrator enters approved CA and exam maxima totaling 100 in Settings. No 30/70 assumption is made.
- Proposed grade rows remain editable in Settings. Confirm the institution's approved scale before publishing results.
- Course registration validates that student and course share the same department and ND level, and the database unique key prevents duplicate registrations for the same term.
- Attendance is saved per registration and date; repeated saves update the existing row.
- Results are saved as DRAFT. This overlay does not publish results or implement student-facing access.
- Reports currently include live student, course, department, faculty, level, attendance and grade counts, plus student CSV export. More specialized term-wise report filters can be added in a later pass.
- Profile details are stored in a separate `admin_profiles` table; username/password remain in the existing `users` table. The admin initializer checks for an existing ADMIN role, so changing the username does not create a duplicate admin after restart.
- All management routes remain under the existing ADMIN security rule and use Spring Security CSRF forms.
- The application uses the existing MariaDB-compatible migration and `JdbcTemplate` for these module screens.

## Verify manually
1. Sign in with the existing administrator credentials.
2. Create at least one academic session in Settings and set it current.
3. Confirm departments, courses and students exist.
4. Register a student to a course in the same department and level.
5. Mark attendance for today and verify the row persists after refresh.
6. Configure the approved CA/exam maxima; only then test draft result entry.
7. Check Reports and download the student CSV.
8. Update the profile and verify that the original ADMIN role is retained.

No GitHub operations are performed by applying this overlay.
