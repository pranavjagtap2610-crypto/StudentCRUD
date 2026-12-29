
package com.smartmatrix.studentcrud;

import com.smartmatrix.studentcrud.entity.Student;
import com.smartmatrix.studentcrud.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;


public class StudentConsoleRunner implements CommandLineRunner {

    private final StudentRepository repository;

    public StudentConsoleRunner(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String input = sc.nextLine();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    updateStudent(sc);
                    break;

                case 4:
                    deleteStudent(sc);
                    break;

                case 5:
                    System.out.println("Application closed.");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // CREATE
    private void addStudent(Scanner sc) {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter student email: ");
        String email = sc.nextLine().trim();

        if (name.isEmpty() || email.isEmpty()) {
            System.out.println("Name and email are required.");
            return;
        }

        Student student = new Student(null, name, email);        repository.save(student);

        System.out.println("Student added successfully!");
    }

    // READ
    private void viewStudents() {
        List<Student> students = repository.findAll();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n----- STUDENT LIST -----");

        for (Student student : students) {
            System.out.println("ID: " + student.getId());
            System.out.println("Name: " + student.getName());
            System.out.println("Email: " + student.getEmail());
            System.out.println("------------------------");
        }
    }

    // UPDATE
    private void updateStudent(Scanner sc) {
        System.out.print("Enter student ID to update: ");
        Long id = readId(sc);

        if (id == null) {
            return;
        }

        Optional<Student> result = repository.findById(id);

        if (result.isEmpty()) {
            System.out.println("Student not found.");
            return;
        }

        Student student = result.get();

        System.out.print("Enter new name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter new email: ");
        String email = sc.nextLine().trim();

        if (name.isEmpty() || email.isEmpty()) {
            System.out.println("Name and email are required.");
            return;
        }

        student.setName(name);
        student.setEmail(email);

        repository.save(student);

        System.out.println("Student updated successfully!");
    }

    // DELETE
    private void deleteStudent(Scanner sc) {
        System.out.print("Enter student ID to delete: ");
        Long id = readId(sc);

        if (id == null) {
            return;
        }

        if (!repository.existsById(id)) {
            System.out.println("Student not found.");
            return;
        }

        repository.deleteById(id);

        System.out.println("Student deleted successfully!");
    }

    private Long readId(Scanner sc) {
        try {
            Long id = Long.parseLong(sc.nextLine());

            if (id <= 0) {
                System.out.println("ID must be positive.");
                return null;
            }

            return id;
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid ID.");
            return null;
        }
    }
}
