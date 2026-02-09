package com.example.SpringMongoDB.enums;

import lombok.Getter;

@Getter
public enum Department {

    CSE(1, "Computer Science Engineering"),
    ECE(2, "Electronics & Communication Engineering"),
    EEE(3, "Electrical & Electronics Engineering"),
    MECH(4, "Mechanical Engineering"),
    CIVIL(5, "Civil Engineering"),
    IT(6, "Information Technology"),
    AIDS(7, "Artificial Intelligence & Data Science");

    private int code;
    private String fullName;

    Department(int code, String fullName) {
        this.code = code;
        this.fullName = fullName;
    }

}