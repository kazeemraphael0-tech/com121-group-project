# CampusFlow Catalogue Stage 1 overlay

This overlay adds the first live catalogue modules: Departments and Courses.

## Included
- Department entity/repository/service/controller and Thymeleaf list/form pages.
- Course entity/repository/service/controller and Thymeleaf list/form pages.
- Safe-delete checks for departments assigned to students/courses and courses with registrations.
- Duplicate department-in-faculty and course-code validation.
- Active Courses and Departments sidebar links.
- StudentRepository count/exists methods used for safe department deletion.
- Catalogue CSS.

## Apply
1. Stop the running Spring Boot application.
2. Back up the current project folder or commit your local work.
3. Extract this ZIP into the project root, preserving folder structure and allowing the listed files to be replaced.
4. Run `mvn test`, then `mvn spring-boot:run`.
5. Open `/departments` and `/courses` after logging in as the existing admin.

Database prerequisites: the additive migration 001 must already have been applied.
This overlay does not alter SQL, users, admin credentials, students data, or GitHub.
