package com.airtribe.learntrack;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {
        if (courseService.getCourses() == null) {
            courseService.setCourses(new ArrayList<>());
        }

        boolean running = true;
        while (running) {
            System.out.println("\n===== LEARNTRACK MAIN MENU =====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");
            switch (readInt("Enter choice: ")) {
                case 1 -> studentMenu();
                case 2 -> courseMenu();
                case 3 -> enrollmentMenu();
                case 0 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    //  MENUS

    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add new student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Deactivate a student");
            System.out.println("0. Back");
            switch (readInt("Enter choice: ")) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudentById();
                case 4 -> deactivateStudent();
                case 0 -> back = true;
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void courseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add new course");
            System.out.println("2. View all courses");
            System.out.println("3. Activate a course");
            System.out.println("4. Deactivate a course");
            System.out.println("0. Back");
            switch (readInt("Enter choice: ")) {
                case 1 -> addCourse();
                case 2 -> viewAllCourses();
                case 3 -> setCourseActive(true);
                case 4 -> setCourseActive(false);
                case 0 -> back = true;
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void enrollmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll a student in a course");
            System.out.println("2. View enrollments for a student");
            System.out.println("3. Mark enrollment as completed");
            System.out.println("4. Mark enrollment as cancelled");
            System.out.println("0. Back");
            switch (readInt("Enter choice: ")) {
                case 1 -> enrollStudent();
                case 2 -> viewEnrollmentsForStudent();
                case 3 -> updateEnrollmentStatus(EnrollmentStatus.COMPLETED);
                case 4 -> updateEnrollmentStatus(EnrollmentStatus.CANCELED);
                case 0 -> back = true;
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    //  STUDENT ACTIONS

    private static void addStudent() {
        try {
            String firstName = readString("First name: ");
            String lastName = readString("Last name: ");
            String email = readString("Email: ");
            String batch = readString("Batch: ");
            int id = IdGenerator.getNextStudentId();

            Student student = new Student(firstName, lastName, email, id, batch, true);
            studentService.addStudent(student);
            System.out.println("Student added with ID " + student.getId() + ".");
        } catch (Exception e) {
            System.out.println("Could not add student: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        List<Student> students = studentService.getStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        students.forEach(System.out::println);
    }

    private static void searchStudentById() {
        try {
            int id = readInt("Student ID: ");
            System.out.println(studentService.getStudentById(id));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        try {
            int id = readInt("Student ID to deactivate: ");
            studentService.deactivateStudent(id);
            System.out.println("Student " + id + " deactivated.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    //  COURSE ACTIONS

    private static void addCourse() {
        try {
            String name = readString("Course name: ");
            String description = readString("Description: ");
            float weeks = readFloat("Duration (weeks): ");
            int id = IdGenerator.getNextCourseId();

            Course course = new Course(id, name, description, weeks, true);
            courseService.addCourse(course);
            System.out.println("Course added with ID " + id + ".");
        } catch (Exception e) {
            System.out.println("Could not add course: " + e.getMessage());
        }
    }

    private static void viewAllCourses() {
        List<Course> courses = courseService.getCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        courses.forEach(System.out::println);
    }

    private static void setCourseActive(boolean active) {
        try {
            int id = readInt("Course ID: ");
            Course course = courseService.getCourseById(id);
            if (active) {
                courseService.activateCourse(course);
            } else {
                courseService.deactivateCourse(course);
            }
            System.out.println("Course " + id + (active ? " activated." : " deactivated."));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ==================================================== ENROLLMENT ACTIONS

    private static void enrollStudent() {
        try {
            Student student = studentService.getStudentById(readInt("Student ID: "));
            Course course = courseService.getCourseById(readInt("Course ID: "));

            if (!student.isActive()) {
                System.out.println("Cannot enroll: student is inactive.");
                return;
            }
            if (!course.isActive()) {
                System.out.println("Cannot enroll: course is inactive.");
                return;
            }
            for (Enrollment e : enrollmentService.getEnrollmentForStudentById(student.getId())) {
                if (e.getCourseId() == course.getId() && e.getStatus() == EnrollmentStatus.ACTIVE) {
                    System.out.println("Student is already enrolled in this course.");
                    return;
                }
            }

            // enrollStudentInCourse() fills in id, studentId, courseId, date and status,
            // so the placeholder values passed to the constructor are overwritten.
            Enrollment enrollment = enrollmentService.enrollStudentInCourse(
                    student, course,
                    LocalDate.now().toString(), EnrollmentStatus.ACTIVE);

            System.out.println("Enrolled " + student.getDisplayedName() + " in "
                    + course.getCourseName() + " (enrollment ID " + enrollment.getId() + ")."); } catch (Exception e) {
            System.out.println("Could not enroll: " + e.getMessage());
        }
    }

    private static void viewEnrollmentsForStudent() {
        try {
            Student student = studentService.getStudentById(readInt("Student ID: "));
            List<Enrollment> list = enrollmentService.getEnrollmentForStudentById(student.getId());
            if (list.isEmpty()) {
                System.out.println("No enrollments found for " + student.getDisplayedName() + ".");
                return;
            }
            System.out.println("Enrollments for " + student.getDisplayedName() + ":");
            for (Enrollment e : list) {
                String courseName;
                try {
                    courseName = courseService.getCourseById(e.getCourseId()).getCourseName();
                } catch (Exception ex) {
                    courseName = "(unknown course)";
                }
                System.out.println("  Enrollment ID: " + e.getId()
                        + " | Course: " + courseName + " (ID " + e.getCourseId() + ")"
                        + " | Date: " + e.getEnrollmentDate()
                        + " | Status: " + e.getStatus());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateEnrollmentStatus(EnrollmentStatus newStatus) {
        try {
            int id = readInt("Enrollment ID: ");
            enrollmentService.updateStatus(id, newStatus);
            System.out.println("Enrollment " + id + " marked as " + newStatus + ".");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static float readFloat(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                float value = Float.parseFloat(sc.nextLine().trim());
                if (value > 0) {
                    return value;
                }
                System.out.println("Value must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Input cannot be empty.");
        }
    }
}