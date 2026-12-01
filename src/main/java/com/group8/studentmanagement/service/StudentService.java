
package com.group8.studentmanagement.service;

import com.group8.studentmanagement.model.Student;
import com.group8.studentmanagement.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Add a new student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Search for a student by ID
    public Optional<Student> getStudentById(Integer id) {
        return studentRepository.findById(id);
    }

    // Remove a student
    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }

    // Get total number of registered students
    public long getTotalStudents() {
        return studentRepository.count();
    }
}
