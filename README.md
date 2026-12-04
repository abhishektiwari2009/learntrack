# LearnTrack

LearnTrack is a console-based Student & Course Management System built using Core Java.
It will allow admins to manage:
Students
Courses
Enrollments

How to compile and run?:
To complile please run command javac Main.java
to Run please run command java Main


## Class Diagram

```mermaid
classDiagram
    direction TB

    class Person {
        #String firstName
        #String lastName
        #int id
        #String email
        +getDisplayedName() String
    }

    class Student {
        -String batch
        -boolean active
    }

    class Trainer

    class Course {
        -int id
        -String courseName
        -String description
        -float durationInWeeks
        -boolean active
    }

    class Enrollment {
        -int id
        -int courseId
        -int studentId
        -String enrollmentDate
        -EnrollmentStatus status
    }

    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELED
    }

    class StudentService {
        -List~Student~ students
        +addStudent(Student)
        +getStudents() List~Student~
        +getStudentById(int) Student
        +deactivateStudent(int)
    }

    class CourseService {
        -List~Course~ courses
        +addCourse(Course)
        +getCourses() List~Course~
        +getCourseById(int) Course
        +activateCourse(Course)
        +deactivateCourse(Course)
    }

    class EnrollmentService {
        -List~Enrollment~ enrollments
        +enrollStudentInCourse(Student, Course, String, EnrollmentStatus) Enrollment
        +getEnrollmentForStudentById(int) List~Enrollment~
        +getEnrollmentById(int) Enrollment
        +updateStatus(int, EnrollmentStatus)
    }

    class IdGenerator {
        -int studentIdCounter$
        -int courseIdCounter$
        -int enrollmentIdCounter$
        +getNextStudentId()$ int
        +getNextCourseId()$ int
        +getNextEnrollmentId()$ int
    }

    class Main {
        +main(String[])$
    }

    Person <|-- Student
    Person <|-- Trainer

    StudentService o-- "0..*" Student
    CourseService o-- "0..*" Course
    EnrollmentService o-- "0..*" Enrollment

    Enrollment ..> Student : studentId
    Enrollment ..> Course : courseId
    Enrollment --> EnrollmentStatus

    EnrollmentService ..> IdGenerator
    Main ..> IdGenerator

    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
```
