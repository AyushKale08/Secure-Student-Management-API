package com.ayush.firstApp;

public class StudentDTO {

    private int id;
    private String name;
    private String college;

    public StudentDTO(int id, String name, String college) {
        this.id = id;
        this.name = name;
        this.college = college;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCollege() {
        return college;
    }
}
