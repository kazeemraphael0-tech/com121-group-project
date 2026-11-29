package com.com121.studentmanagement;

import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            System.out.println("Name: " + student.name);
            System.out.println("Matric Number: " + student.matricNumber);
            System.out.println("Department: " + student.department);
            System.out.println("Age: " + student.age);
            System.out.println("----------------------");
        }
    }

    public void searchStudent(String matricNumber) {
        for (Student student : students) {
            if (student.matricNumber.equalsIgnoreCase(matricNumber)) {
                System.out.println("Student found!");
                System.out.println("Name: " + student.name);
                System.out.println("Department: " + student.department);
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public void deleteStudent(String matricNumber) {
        boolean removed = students.removeIf(
            student -> student.matricNumber.equalsIgnoreCase(matricNumber)
        );

        if (removed) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }
}