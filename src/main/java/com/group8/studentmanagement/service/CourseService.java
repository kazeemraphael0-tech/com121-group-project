package com.group8.studentmanagement.service;

import com.group8.studentmanagement.model.Course;
import com.group8.studentmanagement.repository.CourseRepository;
import com.group8.studentmanagement.repository.DepartmentRepository;
import com.group8.studentmanagement.repository.RegistrationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CourseService {
    private final CourseRepository courses;
    private final DepartmentRepository departments;
    private final RegistrationRepository registrations;

    public CourseService(CourseRepository courses, DepartmentRepository departments,
                         RegistrationRepository registrations) {
        this.courses = courses;
        this.departments = departments;
        this.registrations = registrations;
    }

    @Transactional(readOnly = true)
    public List<Course> search(String q) {
        if (q == null || q.isBlank()) return courses.findAll();
        return courses.findByCourseCodeContainingIgnoreCaseOrCourseTitleContainingIgnoreCase(q.trim(), q.trim());
    }

    @Transactional(readOnly = true)
    public Course get(Integer id) {
        return courses.findById(id).orElseThrow(() -> new com.group8.studentmanagement.exception.NotFoundException("Course not found."));
    }

    public Course save(Course course) {
        String code = course.getCourseCode() == null ? "" : course.getCourseCode().trim().toUpperCase();
        String title = course.getCourseTitle() == null ? "" : course.getCourseTitle().trim();
        if (code.isBlank() || title.isBlank()) throw new IllegalArgumentException("Course code and title are required.");
        if (course.getLevel() == null || (course.getLevel() != 1 && course.getLevel() != 2))
            throw new IllegalArgumentException("Level must be ND1 or ND2.");
        if (course.getCreditUnits() == null || course.getCreditUnits() < 1 || course.getCreditUnits() > 10)
            throw new IllegalArgumentException("Credit units must be between 1 and 10.");
        if (course.getDepartmentId() == null || !departments.existsById(course.getDepartmentId()))
            throw new IllegalArgumentException("Select a valid department.");
        boolean duplicate = course.getCourseId() == null
                ? courses.existsByCourseCodeIgnoreCase(code)
                : courses.existsByCourseCodeIgnoreCaseAndCourseIdNot(code, course.getCourseId());
        if (duplicate) throw new IllegalArgumentException("That course code is already in use.");
        course.setCourseCode(code);
        course.setCourseTitle(title);
        return courses.save(course);
    }

    public void delete(Integer id) {
        get(id);
        if (registrations.existsByCourseId(id))
            throw new IllegalArgumentException("This course has registrations and cannot be deleted.");
        courses.deleteById(id);
    }
}
