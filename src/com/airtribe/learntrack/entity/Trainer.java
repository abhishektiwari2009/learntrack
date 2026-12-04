package com.airtribe.learntrack.entity;

public class Trainer extends Person{
    public Trainer(String firstName, String lastName, int id) {
        super(firstName, lastName, id);
    }

    public Trainer(String firstName, String lastName, int id, String email) {
        super(firstName, lastName, id, email);
    }

    @Override
    public String getDisplayedName() {
        return super.getDisplayedName();
    }
}
