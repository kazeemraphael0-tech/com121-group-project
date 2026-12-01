package com.group8.studentmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Integer courseId;

    @NotBlank @Size(max = 20)
    @Column(name = "course_code", nullable = false, length = 20, unique = true)
    private String courseCode;

    @NotBlank @Size(max = 150)
    @Column(name = "course_title", nullable = false, length = 150)
    private String courseTitle;

    @NotNull @Min(1) @Max(10)
    @Column(name = "credit_units", nullable = false)
    private Integer creditUnits = 2;

    @NotNull @Positive
    @Column(name = "department_id", nullable = false)
    private Integer departmentId;

    @NotNull
    @Column(name = "level", nullable = false)
    private Integer level;

    public Integer getCourseId() { return courseId; }
    public void setCourseId(Integer courseId) { this.courseId = courseId; }
    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
    public String getCourseTitle() { return courseTitle; }
    public void setCourseTitle(String courseTitle) { this.courseTitle = courseTitle; }
    public Integer getCreditUnits() { return creditUnits; }
    public void setCreditUnits(Integer creditUnits) { this.creditUnits = creditUnits; }
    public Integer getDepartmentId() { return departmentId; }
    public void setDepartmentId(Integer departmentId) { this.departmentId = departmentId; }
    public Integer getLevel() { return level; }
    public void setLevel(Integer level) { this.level = level; }
}
