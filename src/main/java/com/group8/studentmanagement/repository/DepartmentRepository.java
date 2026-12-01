package com.group8.studentmanagement.repository;

import com.group8.studentmanagement.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    boolean existsByDepartmentNameIgnoreCaseAndFacultyIgnoreCase(String departmentName, String faculty);
    boolean existsByDepartmentNameIgnoreCaseAndFacultyIgnoreCaseAndDepartmentIdNot(
            String departmentName, String faculty, Integer departmentId);
    List<Department> findByDepartmentNameContainingIgnoreCaseOrFacultyContainingIgnoreCase(
            String departmentName, String faculty);
}
