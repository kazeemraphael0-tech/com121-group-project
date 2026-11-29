package com.com121.studentmanagement;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = input.nextLine();

                    System.out.print("Enter matric number: ");
                    String matric = input.nextLine();

                    System.out.print("Enter department: ");
                    String department = input.nextLine();

                    System.out.print("Enter age: ");
                    int age = input.nextInt();
                    input.nextLine();

                    Student student = new Student(
                        name, matric, department, age
                    );

                    manager.addStudent(student);
                    break;

                case 2:
                    manager.displayStudents();
                    break;

                case 3:
                    System.out.print("Enter matric number: ");
                    String search = input.nextLine();
                    manager.searchStudent(search);
                    break;

                case 4:
                    System.out.print("Enter matric number: ");
                    String delete = input.nextLine();
                    manager.deleteStudent(delete);
                    break;

                case 5:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        input.close();
    }
}