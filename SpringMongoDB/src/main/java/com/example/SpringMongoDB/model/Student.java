package com.example.SpringMongoDB.model;


import com.example.SpringMongoDB.enums.BloodGroup;
import com.example.SpringMongoDB.enums.Department;
import com.example.SpringMongoDB.enums.Gender;
import com.example.SpringMongoDB.enums.StudentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;


@Document
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @MongoId
    private Integer rno;
    private String name;
    private String email;
    private String address;
    private String phone;
    private Gender gender;
    private Department department;
    private StudentStatus status;
    private BloodGroup bloodGroup;
    private Integer year;
}
