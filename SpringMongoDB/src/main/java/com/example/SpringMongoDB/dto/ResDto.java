package com.example.SpringMongoDB.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Student Response Body")
public class ResDto {
    @Schema(description = "Roll Number", example = "1")
    private Integer rno;

    @Schema(description = "Student Name", example = "John Doe")
    private String name;

    @Schema(description = "Email", example = "john@example.com")
    private String email;

    @Schema(description = "Address", example = "New York")
    private String address;

    @Schema(description = "Phone Number", example = "9876543210")
    private String phone;

    @Schema(description = "Gender", example = "Male")
    private String gender;

    @Schema(description = "Department", example = "Computer Science Engineering")
    private String department;

    @Schema(description = "Status", example = "Active")
    private String status;

    @Schema(description = "Blood Group", example = "O+")
    private String bloodGroup;

    @Schema(description = "Year of Study", example = "2")
    private Integer year;
}
