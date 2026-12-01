package com.group8.studentmanagement.repository;

import com.group8.studentmanagement.model.CourseRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegistrationRepository extends JpaRepository<CourseRegistration, Long> {
    boolean existsByCourseId(Integer courseId);
}
