package com.group8.studentmanagement.service;

import com.group8.studentmanagement.exception.NotFoundException;
import com.group8.studentmanagement.model.Department;
import com.group8.studentmanagement.repository.CourseRepository;
import com.group8.studentmanagement.repository.DepartmentRepository;
import com.group8.studentmanagement.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class DepartmentServiceTest {

    private DepartmentRepository departments;
    private StudentRepository students;
    private CourseRepository courses;
    private DepartmentService service;

    @BeforeEach
    void setUp() {
        departments = mock(DepartmentRepository.class);
        students = mock(StudentRepository.class);
        courses = mock(CourseRepository.class);
        service = new DepartmentService(departments, students, courses);
    }

    private Department department(String name, String faculty) {
        Department d = new Department();
        d.setDepartmentName(name);
        d.setFaculty(faculty);
        return d;
    }

    @Test
    void saveTrimsAndPersists() {
        when(departments.save(any(Department.class))).thenAnswer(i -> i.getArgument(0));
        Department saved = service.save(department("  Computer Science ", " Science "));
        assertEquals("Computer Science", saved.getDepartmentName());
        assertEquals("Science", saved.getFaculty());
    }

    @Test
    void saveRejectsBlankFields() {
        assertThrows(IllegalArgumentException.class, () -> service.save(department(" ", "Science")));
        assertThrows(IllegalArgumentException.class, () -> service.save(department("Computer Science", "")));
        verify(departments, never()).save(any(Department.class));
    }

    @Test
    void saveRejectsDuplicate() {
        when(departments.existsByDepartmentNameIgnoreCaseAndFacultyIgnoreCase("Computer Science", "Science"))
                .thenReturn(true);
        assertThrows(IllegalArgumentException.class,
                () -> service.save(department("Computer Science", "Science")));
    }

    @Test
    void getThrowsNotFoundForMissingDepartment() {
        when(departments.findById(7)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> service.get(7));
    }

    @Test
    void deleteBlockedWhileStudentsOrCoursesAssigned() {
        when(departments.findById(1)).thenReturn(Optional.of(department("A", "B")));
        when(students.existsByDepartmentId(1)).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () -> service.delete(1));
        verify(departments, never()).deleteById(any());
    }
}
