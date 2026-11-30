# COM 121 Group 8 - Database Design Document

**Name:** OSENI FAVOUR AYOMIDE
**Matric Number:** F/ND/25/3210381
**Task:** Member 3 - Design the Database Structure and ER Diagram

## 1. Introduction
This document describes the database design for the Student Management System. The system allows authorised users to manage student records, including adding, viewing, searching, editing, and deleting students.

## 2. Tables Overview
The database contains three tables: departments, students, and users. These tables store all the information required for the system to function.

## 3. Table List

### Departments
| Column | Type | Constraint |
| --- | --- | --- |
| department_id | INT | Primary Key |
| department_name | VARCHAR | Not Null |
| faculty | VARCHAR | Not Null |

### Students
| Column | Type | Constraint |
| --- | --- | --- |
| student_id | INT | Primary Key |
| matric_no | VARCHAR | Unique, Not Null |
| first_name | VARCHAR | Not Null |
| last_name | VARCHAR | Not Null |
| email | VARCHAR | Unique, Not Null |
| phone | VARCHAR | - |
| department_id | INT | Foreign Key |
| level | INT | Not Null |
| gender | VARCHAR | Not Null |
| date_of_birth | DATE | - |
| created_at | DATETIME | Not Null |

### Users
| Column | Type | Constraint |
| --- | --- | --- |
| user_id | INT | Primary Key |
| username | VARCHAR | Unique, Not Null |
| password_hash | VARCHAR | Not Null |
| role | VARCHAR | Not Null |
| created_at | DATETIME | Not Null |

## 4. Table Details

**Departments table:** Stores the departments in the school. Each department has a unique ID, a name, and a faculty.

**Students table:** Stores the personal and academic information of each student. Each student has a unique ID and matriculation number. The department_id links each student to a department.

**Users table:** Stores the login details of authorised users. Passwords are stored as a hash, not as plain text, for security.

## 5. Relationships
- One department has many students.
- One student belongs to one department.
- This is a One-to-Many relationship.
- It is implemented through the Foreign Key `department_id` in the students table, which refers to `department_id` in the departments table.
- The users table is independent and has no direct relationship with students or departments.

## 6. Primary Keys and Foreign Keys
- **Primary Keys:** `department_id` in departments, `student_id` in students, `user_id` in users. They uniquely identify each record.
- **Foreign Key:** `department_id` in students. It ensures every student is linked to a valid department.
- **Unique Fields:** `matric_no` and `email` in students, and `username` in users. They prevent duplicate records.

## 7. Assumptions
- Each student belongs to only one department.
- Matriculation numbers and emails are unique.
- Only authorised users can log in and manage records.
- The level field stores values such as 100, 200, 300, and 400.

## 8. ER Diagram
See the file `er-diagram.png` in this same folder.

## 9. Conclusion
This design provides a simple, clear, and organised structure for storing student information. It will be used by other members to create the tables and build the application features.
