package com.group8.studentmanagement.model;

import jakarta.persistence.*;

@Entity
@Table(name = "course_registrations")
public class CourseRegistration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "registration_id")
    private Long registrationId;

    @Column(name = "course_id", nullable = false)
    private Integer courseId;

    public Long getRegistrationId() { return registrationId; }
    public Integer getCourseId() { return courseId; }
}
