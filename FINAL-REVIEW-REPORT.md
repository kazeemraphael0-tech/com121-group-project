# CampusFlow Final Review Report

## What was inspected
Whole project: pom.xml, application.properties, all Java (config, 6 controllers, 4 services, models, repositories, exceptions), all 19 Thymeleaf templates and fragments, 4 CSS files, JS, SQL schema/migrations/verification, existing tests, overlay docs.

## Real problems found and fixed
1. **Success/error messages never displayed** on Students, Registrations, Attendance, Results, Reports, Settings, Profile and Dashboard. Controllers set `successMessage`/`errorMessage`, but the shared flash fragment only read `flashSuccess`/`flashError`. The fragment now reads both. Courses/Departments now use the same fragment.
2. **Registrations page unreachable** (no navigation link). Added a sidebar entry; the page highlights correctly.
3. **Dashboard shortcuts for Courses and Reports were disabled "Coming soon"** although both modules exist. They are now real links.
4. **Missing records produced a 500 page** (edit unknown student/course/department). They now raise `NotFoundException` and show the 404 page.
5. **Raw SQL/parser text could appear in error banners** (all catch-all handlers in AcademicOperationsController). Added a `msg()` helper that returns friendly messages.
6. **Profile: changing username or password left a stale session**, so the profile page broke until manual logout. Now the session is signed out and the user is sent to the login page after such a change.
7. **Grading rules could overlap** or update a non-existent grade silently. Added an overlap check and a not-found check; grading and assessment changes are now audit-logged.
8. **Attendance default date used the JVM clock**, not the configured `app.timezone`. Now uses the application `Clock`.
9. **Student save accepted a non-existent department id.** Now validated.
10. **Courses list showed a raw "Department ID".** Now shows the department name.
11. **`DatabaseConnectionTest` failed `mvn test` on any machine without a live DB.** It now runs only when `DB_TEST_ENABLED=true`, matching `.env.example`.
12. Empty states added for Results, Settings sessions and Reports tables; settings tables are horizontally scrollable on phones.

## UI completed this pass
Status badges (results status, current session, attendance status), modal/dropdown/tooltip styling, breadcrumbs on every page, loading state (spinner and double-submit guard on form buttons), 403/404/500 pages verified to use the dashboard system.

## Tests and checks actually run
- **Maven compile / `mvn test`: NOT RUN.** This environment has a JRE only (no `javac`), no Maven, and no network to fetch dependencies. The Java changes are therefore uncompiled. A crude brace/paren balance check of all Java files passed, which is not a compile.
- **New unit tests written but NOT executed:** CourseServiceTest (7), DepartmentServiceTest (5), QueryStringsTest (1).
- **JavaScript:** `campusflow.js` syntax-checked with Node (passes).
- **Visual:** all 13 page templates were rendered statically in headless Chromium (Bootstrap 5.3.2 from a local copy, not the CDN) at 1440px and 390px; no horizontal overflow at either width after fixes. Thymeleaf was not executed, so rows/empty states appear as template placeholders in those renders, and icon fonts and Plus Jakarta Sans did not load offline.

## Not verified / remaining
- Compilation, the new tests, and every form/search/CRUD flow against a real database.
- Live login, CSRF and the new sign-out-after-profile-change flow.
- Thymeleaf expression evaluation in the edited templates.
- Known unchanged limits: results are saved as DRAFT only (no publish workflow); changing assessment maxima does not re-validate existing results; the dashboard charts are still labelled demo data; `member16-dashboard-preview/` is unused and still contains the old toggle.
