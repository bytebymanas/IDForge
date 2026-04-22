package com.idforge.model;

public class Person {
    private String name;
    private String personId;
    private String branch;
    private String generatedId;
    private String photoPath;

    public Person(String name, String personId, String branch, String generatedId, String photoPath) {
        this.name = name;
        this.personId = personId;
        this.branch = branch;
        this.generatedId = generatedId;
        this.photoPath = photoPath;
    }

    public String getName() {
        return name;
    }

    public String getPersonId() {
        return personId;
    }

    public String getBranch() {
        return branch;
    }

    public String getGeneratedId() {
        return generatedId;
    }

    public String getPhotoPath() {
        return photoPath;
    }
}
