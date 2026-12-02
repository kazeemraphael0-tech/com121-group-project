# CampusFlow UI Consistency Report

## Root cause (confirmed from code)
Only the dashboard used `cf-*` classes. Students, Attendance, Results, Reports, Settings, Profile and Registrations used plain Bootstrap (`.card`, `.table`, `.form-control`, `.form-select`, `.btn-primary`, `.alert`) which render white/black and were never restyled. Courses/Departments used a separate `campusflow-catalogue.css` with semi-transparent hard-coded colours.

## Changes
- **Light/dark toggle removed.** Dark dashboard theme is the only theme (`layout.html`, `dashboard.css`; `data-bs-theme="dark"` set on `<html>`).
- **One shared "Bootstrap bridge"** at the end of `campusflow-modules.css` maps all Bootstrap components onto the dashboard tokens: cards, inputs, selects, date inputs, labels, tables, buttons (gradient primary, same hover lift), alerts, headings, muted text.
- **Animations unified:** every page uses the dashboard's `cf-rise` staggered entrance, same hover lift on cards/buttons, same focus ring and transitions.
- `campusflow-catalogue.css` merged into the bridge and deleted (link removed from layout).
- Templates: all pages now use `<main class="cf-content">`; Students list/form use the same page heading as Courses/Departments.
- Backend, routes, field names, CSRF, database: untouched.

## Not done / manual checks needed
- Maven build and browser preview were not run in this environment (no Maven/browser access), so nothing is visually verified. Please run `mvn clean test` and check each page.
- `member16-dashboard-preview/` (standalone static preview) still contains the old toggle; it is not used by the app.
- Login page uses its own `login.css` (already dark); not changed.
