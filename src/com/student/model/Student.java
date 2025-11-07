package com.student.model;

public class Student {
    private int id;
    private String name;
    private String email;
    private String course;
    private String address;

    // Default constructor
    public Student() {
    }

    // Parameterized constructor
    public Student(String name, String email, String course, String address) {
        this.name = name;
        this.email = email;
        this.course = course;
        this.address = address;
    }

    // Full constructor with id
    public Student(int id, String name, String email, String course, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.address = address;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", course='" + course + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}

