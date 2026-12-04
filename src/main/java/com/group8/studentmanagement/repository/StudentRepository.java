package com.group8.studentmanagement.repository;

import com.group8.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    boolean existsByMatricNoIgnoreCase(String matricNo);

    boolean existsByMatricNoIgnoreCaseAndStudentIdNot(String matricNo, Integer studentId);

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndStudentIdNot(String email, Integer studentId);

    long countByDepartmentId(Integer departmentId);
}
