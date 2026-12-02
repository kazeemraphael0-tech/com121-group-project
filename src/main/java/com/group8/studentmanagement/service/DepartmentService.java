package com.group8.studentmanagement.service;

import com.group8.studentmanagement.model.Department;
import com.group8.studentmanagement.repository.CourseRepository;
import com.group8.studentmanagement.repository.DepartmentRepository;
import com.group8.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class DepartmentService {
    private final DepartmentRepository departments;
    private final StudentRepository students;
    private final CourseRepository courses;

    public DepartmentService(DepartmentRepository departments, StudentRepository students,
                             CourseRepository courses) {
        this.departments = departments;
        this.students = students;
        this.courses = courses;
    }

    @Transactional(readOnly = true)
    public List<Department> search(String q) {
        if (q == null || q.isBlank()) return departments.findAll();
        return departments.findByDepartmentNameContainingIgnoreCaseOrFacultyContainingIgnoreCase(q.trim(), q.trim());
    }

    @Transactional(readOnly = true)
    public Department get(Integer id) {
        return departments.findById(id).orElseThrow(() -> new com.group8.studentmanagement.exception.NotFoundException("Department not found."));
    }

    public Department save(Department department) {
        String name = department.getDepartmentName() == null ? "" : department.getDepartmentName().trim();
        String faculty = department.getFaculty() == null ? "" : department.getFaculty().trim();
        if (name.isBlank() || faculty.isBlank()) throw new IllegalArgumentException("Department and faculty are required.");
        department.setDepartmentName(name);
        department.setFaculty(faculty);
        boolean duplicate = department.getDepartmentId() == null
                ? departments.existsByDepartmentNameIgnoreCaseAndFacultyIgnoreCase(name, faculty)
                : departments.existsByDepartmentNameIgnoreCaseAndFacultyIgnoreCaseAndDepartmentIdNot(
                        name, faculty, department.getDepartmentId());
        if (duplicate) throw new IllegalArgumentException("That department already exists in this faculty.");
        return departments.save(department);
    }

    @Transactional(readOnly = true)
    public long studentCount(Integer id) { return students.countByDepartmentId(id); }

    @Transactional(readOnly = true)
    public long courseCount(Integer id) { return courses.countByDepartmentId(id); }

    public void delete(Integer id) {
        get(id);
        if (students.existsByDepartmentId(id) || courses.existsByDepartmentId(id)) {
            throw new IllegalArgumentException("This department cannot be deleted while students or courses are assigned to it.");
        }
        departments.deleteById(id);
    }
}
