package com.airtribe.learntrack.entity;

import java.util.Objects;

public class Course {
    private int id;
    private String courseName;
    private String description;
    private float durationInWeeks;
    private boolean active;
    public Course() {
    }

    public Course(int id, String courseName, String description, float durationInWeeks, boolean active) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = active;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return id == course.id &&  Objects.equals(courseName, course.courseName) ;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, courseName, description, durationInWeeks, active);
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public float getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(float durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
    @Override
    public String toString() {
        return "Course [id=" + id + ", courseName=" + courseName + ", description=" + description+ ", durationInWeeks=" + durationInWeeks + ", active=" + active + "]";
    }
}
