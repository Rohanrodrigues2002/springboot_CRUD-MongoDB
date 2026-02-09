package com.example.SpringMongoDB.enums;

import lombok.Getter;

@Getter
public enum StudentStatus {

    ACTIVE(1, "Active"),
    INACTIVE(2, "Inactive"),
    GRADUATED(3, "Graduated"),
    SUSPENDED(4, "Suspended"),
    DROPPED_OUT(5, "Dropped Out");

    private int code;
    private String displayName;

    StudentStatus(int code, String displayName) {
        this.code = code;
        this.displayName = displayName;
    }

}