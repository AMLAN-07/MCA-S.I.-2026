package org.example.entity;

import org.springframework.beans.factory.annotation.Value;

public class Student {
    private int id;
    private String name;
    private String course;
    private int number;

    @Value("${student.id}")
    public void setId(int id) {
        this.id = id;
    }
    @Value("${student.name}")
    public void setName(String name) {
        this.name = name;
    }
    @Value("${student.course}")
    public void setCourse(String course) {
        this.course = course;
    }
    @Value("${student.number}")
    public void setNumber(int number) {
        this.number = number;
    }

        public Student(int id, String name, String course,
                   int number) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.number = number;

    }


    public void displayInfo() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Student Course: " + course);
        System.out.println("Student Number: " + number);
    }
}
