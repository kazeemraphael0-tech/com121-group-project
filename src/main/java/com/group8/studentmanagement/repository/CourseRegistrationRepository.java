package com.group8.studentmanagement.repository;

import com.group8.studentmanagement.model.CourseRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface CourseRegistrationRepository extends JpaRepository<CourseRegistration, Integer> {

    boolean existsByStudentIdAndCourseIdAndSessionIdAndSemester(
            Integer studentId, Integer courseId, Integer sessionId, String semester);

    long countByStudentId(Integer studentId);

    long countByCourseId(Integer courseId);

    long countBySessionId(Integer sessionId);
}
