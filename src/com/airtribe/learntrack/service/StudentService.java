package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

private List<Student> students = new ArrayList<>();

public List<Student> getStudents() {
    return students;
}
public void addStudent(Student student) {
    students.add(student);
}
public void removeStudent(Student student) throws InvalidInputException {

    boolean found = false;
    for (Student s : students) {
        if (s.getId() == student.getId()) {
            students.remove(student);
            found = true;
        }


    }
    if (!found) {
        throw new InvalidInputException("Student not found");
    }
}
public void listStudents() {
    for (Student student : students) {
        System.out.println(student);
    }
}

public Student getStudentById(int id) throws EntityNotFoundException {
    for (Student student : students) {
        if (student.getId() == id) {

            return student;
        }
    }
    throw new EntityNotFoundException("Student not found");

}

public void deactivateStudent(int id) throws EntityNotFoundException {
    boolean found = false;
    for (Student student : students) {
        if (student.getId() == id) {
            student.setActive(false);
            found = true;
        }
    }
    if (!found) {
        throw new EntityNotFoundException("Student not found");
    }
}

}
