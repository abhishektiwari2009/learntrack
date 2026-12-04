package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.enums.EnrollmentStatus;

import java.util.Objects;

public class Enrollment {
    private int id;
    private int courseId;
    private int studentId;
    private String enrollmentDate;
    private EnrollmentStatus status;

    public Enrollment() {

    }
    public int getId() {
        return id;
    }

    public Enrollment(int id, int courseId, int studentId, String enrollmentDate, EnrollmentStatus status) {
        this.id = id;
        this.courseId = courseId;
        this.studentId = studentId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(String enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Enrollment)) return false;
        Enrollment other = (Enrollment) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Enrollment[id=" + id
                + ", courseId=" + courseId
                + ", studentId=" + studentId
                + ", enrollmentDate='" + enrollmentDate + '\''
                + ", status=" + status
                + ']';
    }
}
