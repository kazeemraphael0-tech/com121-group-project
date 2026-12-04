package com.group8.studentmanagement.repository;

import com.group8.studentmanagement.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

    boolean existsByFacultyIgnoreCaseAndDepartmentNameIgnoreCase(String faculty, String departmentName);

    boolean existsByFacultyIgnoreCaseAndDepartmentNameIgnoreCaseAndDepartmentIdNot(
            String faculty, String departmentName, Integer departmentId);
}
