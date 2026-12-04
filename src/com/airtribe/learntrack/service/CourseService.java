package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private List<Course> courses = new ArrayList<>();

    public List<Course> getCourses() {
        return courses;
    }
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public Course getCourseById(int id) throws EntityNotFoundException {
        for (Course course : courses) {
            if (id == course.getId()) {
                return course;
            }
        }
     throw new EntityNotFoundException("Course with id " + id + " not found");
    }

    public void addCourse(Course course)  {
        courses.add(course);
    }

    public void deactivateCourse(Course course) throws EntityNotFoundException {

        boolean found = false;
        for (Course c : courses) {
            if (c.getId() == course.getId()) {
                c.setActive(false);
                found = true;
            }
        }
        if (!found) {
            throw new EntityNotFoundException("Course with id " + course.getId() + " not found");
        }
    }

    public void activateCourse(Course course) throws EntityNotFoundException {

        boolean found = false;
        for (Course c : courses) {
            if (c.getId() == course.getId()) {
                c.setActive(true);
                found = true;
            }
        }
        if (!found) {
            throw new EntityNotFoundException("Course with id " + course.getId() + " not found");
        }
    }

    public void viewAllCourses() {
        for (Course course : courses) {
            System.out.println(course);
        }
    }

}
