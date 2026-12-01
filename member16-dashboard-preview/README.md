# CampusFlow Dashboard (COM 121 Group 8, Member 16)

Main dashboard shown after a successful login.
Stack: **HTML5, CSS3, Bootstrap 5, Thymeleaf**. There is **no custom JavaScript** in this folder.

```
member16-dashboard-preview/
├── dashboard.html
├── README.md
└── assets/
    └── css/
        └── dashboard.css
```

## 1. Preview it

1. Extract the ZIP.
2. Double-click `dashboard.html` (opens in Chrome, Edge, Firefox or Safari).
3. You need an internet connection once: Bootstrap, Bootstrap Icons and the Google font load from CDNs.

In the preview the browser ignores `th:*` attributes, so the demo values written inside the tags are shown (for example `1,248`).

### What works in the preview (CSS only)
| Feature | How |
|---|---|
| Dark / light theme switch (moon / sun button) | hidden checkbox + label |
| Mobile sidebar open / close (menu button, close button, tap the backdrop) | hidden checkbox + label |
| Notification and profile dropdowns | native HTML `<details>` |
| Entrance, hover, chart and dropdown animations | CSS keyframes / transitions |
| Reduced-motion support | `prefers-reduced-motion` |

Limits of the no-JavaScript approach: the theme choice is **not remembered** after a page reload, and an open dropdown closes only when you click its button again.

## 2. Move it into the Spring Boot project

| From this folder | To the shared project |
|---|---|
| `dashboard.html` | `src/main/resources/templates/dashboard.html` |
| `assets/css/dashboard.css` | `src/main/resources/static/css/dashboard.css` |

The `<link>` tag already carries both paths (`href="assets/css/..."` for preview, `th:href="@{/css/dashboard.css}"` for Spring Boot), so no editing is needed. Do not overwrite another member's `pom.xml` or files.

## 3. What the backend must supply (still to do)

A `DashboardController` that returns the `dashboard` template. Example only, adapt to the real service names:

```java
@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {
        model.addAttribute("adminName", principal.getName());
        model.addAttribute("totalStudents", studentRepository.count());
        // totalCourses, totalDepartments, todaysAttendance, recentActivities ...
        return "dashboard";
    }
}
```

| Model attribute | Used by | Status |
|---|---|---|
| `adminName`, `adminInitials` | welcome text, profile | needs controller |
| `totalStudents` | Total Students card | needs controller |
| `totalCourses` | Total Courses card | needs Courses module |
| `totalDepartments` | Total Departments card | needs Departments module |
| `todaysAttendance` (e.g. `"92%"`) | Today's Attendance card | needs Attendance module |
| `recentActivities` (items with `title`, `detail`, `timeAgo`) | Recent Activities list; shows "No recent activity" when empty | needs an activity log |

Also needed:
- **Login redirect:** the existing login system must redirect to `/dashboard` after success, and `/dashboard` must be protected by it. This was not changed here.
- **Routes:** sidebar and quick-action links point to `/students`, `/students/add`, `/courses`, `/departments`, `/attendance`, `/results`, `/reports`, `/settings`, `/profile`. Any route a teammate has not built yet will return a 404 until their module is merged. Adjust the paths in the `th:href` attributes to match the real routes.
- **Search:** sends `GET /students?q=...`. Works only if the Students module reads `q`.
- **Logout:** posts to `/logout` with a CSRF token (Spring Security default).
- **Charts:** the enrollment and attendance charts use fixed demo values (CSS custom properties in the HTML/CSS). Real data-driven charts need a chart library or server-side values, which is a decision for the group.
- **Preview banner:** shown automatically while `totalStudents` is missing, and disappears once the controller supplies real data.

## 4. Browser support

Uses modern CSS (`:has()`, `color-mix()`, `@property`). Works in current Chrome, Edge, Firefox and Safari. Very old browsers will show less polished colours and no donut animation, but the content stays readable.
