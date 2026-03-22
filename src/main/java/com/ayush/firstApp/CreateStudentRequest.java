package com.ayush.firstApp;

import jakarta.validation.constraints.*;

public class CreateStudentRequest {

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @Min(value = 1, message = "Age must be positive")
    @Max(value = 120, message = "Invalid age")
    private int age;

    @NotBlank(message = "College cannot be empty")
    private String college;

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCollege() {
        return college;
    }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setCollege(String college) { this.college = college; }
}
