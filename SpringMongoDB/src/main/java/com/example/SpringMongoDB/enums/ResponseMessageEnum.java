package com.example.SpringMongoDB.enums;

public enum ResponseMessageEnum {

    // Success Responses
    SUCCESS(200, "Success"),
    STUDENT_CREATED_SUCCESSFULLY(201, "Student Created Successfully"),
    STUDENT_UPDATED_SUCCESSFULLY(200, "Student Updated Successfully"),
    STUDENT_DELETED_SUCCESSFULLY(200, "Student Deleted Successfully"),
    STUDENT_FETCHED_SUCCESSFULLY(200, "Student Fetched Successfully"),
    STUDENTS_FETCHED_SUCCESSFULLY(200, "All Students Fetched Successfully"),

    // Error Responses
    BAD_REQUEST(400, "Bad Request"),
    ROLL_NUMBER_REQUIRED(400, "Roll number is required"),
    STUDENT_NAME_REQUIRED(400, "Student name is required"),
    GENDER_REQUIRED(400, "Gender is required"),
    DEPARTMENT_REQUIRED(400, "Department is required"),
    STUDENT_ALREADY_EXISTS(400, "Student with this roll number already exists"),
    INVALID_ENUM_VALUE(400, "Invalid enum value provided"),
    UN_AUTHORIZED(401, "Unauthorized access or missing token"),
    ACCESS_FORBIDDEN(403, "Requested resource requires elevated permission"),
    STUDENT_NOT_FOUND(404, "Student not found"),
    NO_STUDENTS_FOUND(404, "No students found"),
    DOES_NOT_EXIST(404, "Requested resource does not exist"),
    INTERNAL_SERVER_ERROR(500, "Internal server error, please try later"),
    FAILURE(500, "Failed");

    private int status;
    private String message;

    ResponseMessageEnum(int status, String message) {
        this.status = status;
        this.message = message;
    }

    public int getStatus() {
        return this.status;
    }

    public String getMessage() {
        return this.message;
    }
}