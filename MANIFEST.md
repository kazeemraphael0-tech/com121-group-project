# Overlay manifest

## New files
- `OVERLAY-README.md`
- `APPLY-INSTRUCTIONS.txt`
- `database/migrations/002_admin_profiles.sql`
- `src/main/java/com/group8/studentmanagement/controller/AcademicOperationsController.java`
- `src/main/java/com/group8/studentmanagement/controller/StudentController.java`
- `src/main/resources/templates/academic/attendance.html`
- `src/main/resources/templates/academic/profile.html`
- `src/main/resources/templates/academic/registrations.html`
- `src/main/resources/templates/academic/reports.html`
- `src/main/resources/templates/academic/results.html`
- `src/main/resources/templates/academic/settings.html`
- `src/main/resources/templates/students/form.html`
- `src/main/resources/templates/students/list.html`

## Replaced files
- `src/main/java/com/group8/studentmanagement/config/AdminAccountInitializer.java` — prevents duplicate admin creation after a username change.
- `src/main/java/com/group8/studentmanagement/controller/GlobalModelAttributes.java` — displays the saved administrator name throughout the app.
- `src/main/java/com/group8/studentmanagement/repository/UserRepository.java` — adds an ADMIN-role existence check for safe initialization.
- `src/main/java/com/group8/studentmanagement/controller/DashboardController.java` — connects dashboard cards and activity feed to database values.
- `src/main/resources/templates/fragments/layout.html` — enables links to the added modules and profile.
- `src/main/resources/templates/dashboard.html` — removes demonstration analytics and adds live-module shortcuts and activity feed.

## Preserved
All other existing project files, Java configuration, authentication classes, entities, repositories, services, database migrations, CSS/JS assets, and Member 16 contribution remain untouched.
