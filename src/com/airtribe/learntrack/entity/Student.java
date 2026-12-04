package com.airtribe.learntrack.entity;

public class Student extends Person {
    private String batch;
    private boolean active;


    public Student(String firstName, String lastName, int id, String batch, boolean active) {
        super(firstName, lastName,id);
        this.batch = batch;
        this.active = active;
    }

    public Student(String firstName, String lastName, String email, int id, String batch, boolean active) {
       super(firstName, lastName, id, email);
        this.batch = batch;
        this.active = active;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public int getId() {
        return id;
    }

    public boolean isActive() {
        return active;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayedName() {
        return super.getDisplayedName();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Student)) return false;

        Student other = (Student) obj;

        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "Student[id=" + id
                + ", firstName='" + firstName + '\''
                + ", lastName='" + lastName + '\''
                + ", email='" + email + '\''
                + ", batch='" + batch + '\''
                + ", active=" + active
                + ']';
    }
}
