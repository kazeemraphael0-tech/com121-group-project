package com.group8.studentmanagement.repository;

import com.group8.studentmanagement.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Integer> {
    boolean existsByCourseCodeIgnoreCase(String courseCode);
    boolean existsByCourseCodeIgnoreCaseAndCourseIdNot(String courseCode, Integer courseId);
    boolean existsByDepartmentId(Integer departmentId);
    long countByDepartmentId(Integer departmentId);
    List<Course> findByCourseCodeContainingIgnoreCaseOrCourseTitleContainingIgnoreCase(
            String courseCode, String courseTitle);
    List<Course> findByDepartmentIdAndLevel(Integer departmentId, Integer level);
}
