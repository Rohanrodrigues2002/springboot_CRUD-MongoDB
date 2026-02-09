package com.example.SpringMongoDB.dto;

import com.example.SpringMongoDB.enums.BloodGroup;
import com.example.SpringMongoDB.enums.Department;
import com.example.SpringMongoDB.enums.Gender;
import com.example.SpringMongoDB.enums.StudentStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Student Request Body")
public class ReqDTO {
    @Schema(description = "Roll Number", example = "1", required = true)
    private Integer rno;

    @Schema(description = "Student Name", example = "John Doe", required = true)
    private String name;

    @Schema(description = "Email", example = "john@example.com")
    private String email;

    @Schema(description = "Address", example = "New York")
    private String address;

    @Schema(description = "Phone Number", example = "9876543210")
    private String phone;

    @Schema(description = "Gender", example = "MALE")
    private Gender gender;

    @Schema(description = "Department", example = "CSE")
    private Department department;

    @Schema(description = "Student Status", example = "ACTIVE")
    private StudentStatus status;

    @Schema(description = "Blood Group", example = "O_POSITIVE")
    private BloodGroup bloodGroup;

    @Schema(description = "Year of Study", example = "2")
    private Integer year;
}
