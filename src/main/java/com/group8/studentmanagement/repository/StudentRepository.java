package com.group8.studentmanagement.repository;

import com.group8.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    boolean existsByDepartmentId(Integer departmentId);
    long countByDepartmentId(Integer departmentId);
}
