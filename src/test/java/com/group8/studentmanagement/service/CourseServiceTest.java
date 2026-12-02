package com.group8.studentmanagement.service;

import com.group8.studentmanagement.exception.NotFoundException;
import com.group8.studentmanagement.model.Course;
import com.group8.studentmanagement.repository.CourseRepository;
import com.group8.studentmanagement.repository.DepartmentRepository;
import com.group8.studentmanagement.repository.RegistrationRepository;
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

class CourseServiceTest {

    private CourseRepository courses;
    private DepartmentRepository departments;
    private RegistrationRepository registrations;
    private CourseService service;

    @BeforeEach
    void setUp() {
        courses = mock(CourseRepository.class);
        departments = mock(DepartmentRepository.class);
        registrations = mock(RegistrationRepository.class);
        service = new CourseService(courses, departments, registrations);
    }

    private Course validCourse() {
        Course c = new Course();
        c.setCourseCode(" com121 ");
        c.setCourseTitle(" Intro to Computing ");
        c.setCreditUnits(2);
        c.setLevel(1);
        c.setDepartmentId(5);
        return c;
    }

    @Test
    void saveNormalisesCodeAndTitle() {
        when(departments.existsById(5)).thenReturn(true);
        when(courses.save(any(Course.class))).thenAnswer(i -> i.getArgument(0));

        Course saved = service.save(validCourse());

        assertEquals("COM121", saved.getCourseCode());
        assertEquals("Intro to Computing", saved.getCourseTitle());
    }

    @Test
    void saveRejectsBlankCode() {
        Course c = validCourse();
        c.setCourseCode("  ");
        assertThrows(IllegalArgumentException.class, () -> service.save(c));
        verify(courses, never()).save(any(Course.class));
    }

    @Test
    void saveRejectsInvalidLevelAndUnits() {
        Course badLevel = validCourse();
        badLevel.setLevel(3);
        assertThrows(IllegalArgumentException.class, () -> service.save(badLevel));

        Course badUnits = validCourse();
        badUnits.setCreditUnits(11);
        assertThrows(IllegalArgumentException.class, () -> service.save(badUnits));
    }

    @Test
    void saveRejectsUnknownDepartment() {
        when(departments.existsById(5)).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> service.save(validCourse()));
    }

    @Test
    void saveRejectsDuplicateCode() {
        when(departments.existsById(5)).thenReturn(true);
        when(courses.existsByCourseCodeIgnoreCase("COM121")).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () -> service.save(validCourse()));
    }

    @Test
    void getThrowsNotFoundForMissingCourse() {
        when(courses.findById(99)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> service.get(99));
    }

    @Test
    void deleteBlockedWhenRegistrationsExist() {
        when(courses.findById(1)).thenReturn(Optional.of(validCourse()));
        when(registrations.existsByCourseId(1)).thenReturn(true);
        assertThrows(IllegalArgumentException.class, () -> service.delete(1));
        verify(courses, never()).deleteById(any());
    }
}
