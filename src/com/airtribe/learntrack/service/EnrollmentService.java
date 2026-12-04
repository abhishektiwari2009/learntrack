package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
   private List<Enrollment> enrollments = new ArrayList<>();

   public boolean addEnrollment(Enrollment enrollment) {
       return enrollments.add(enrollment);
   }
   public List<Enrollment> getEnrollments() {
       return enrollments;
   }

   public List<Enrollment> getEnrollmentForStudentById(int id) {

       List<Enrollment> enrollmentsForStudent = new ArrayList<>();
       for (Enrollment enrollment : enrollments) {
           if (enrollment.getStudentId() == id) {
               enrollmentsForStudent.add(enrollment);
           }
       }

       return enrollmentsForStudent;
   }
   public  Enrollment enrollStudentInCourse(Student student, Course course, String enrollmentDate, EnrollmentStatus status) {
       Enrollment enrollment = new Enrollment();
       enrollment.setId(IdGenerator.getNextEnrollmentId());
       enrollment.setStudentId(student.getId());
       enrollment.setCourseId(course.getId());
       enrollment.setEnrollmentDate(enrollmentDate);
       enrollment.setStatus(status);
       enrollments.add(enrollment);

       return enrollment;
   }

    public Enrollment getEnrollmentById(int id) throws EntityNotFoundException {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return enrollment;
            }
        }
        throw new EntityNotFoundException("Enrollment with id " + id + " not found");
    }
    public void updateStatus(int id, EnrollmentStatus newStatus) throws EntityNotFoundException {
        Enrollment enrollment = getEnrollmentById(id);
        enrollment.setStatus(newStatus);
    }
}
