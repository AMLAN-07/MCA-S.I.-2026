package org.example.entity;

import java.util.ArrayList;

public class University {
    private int id;
    private String name;
    University university;
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    ArrayList<Integer> Marks;

    @Override
    public String toString() {
        return "University{" +
                "university=" + university +
                '}';
    }

    public void Student(){System.out.println("Student object created");

    }
}
