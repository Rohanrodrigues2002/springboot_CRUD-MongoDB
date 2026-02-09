package com.example.SpringMongoDB.Controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import com.example.SpringMongoDB.Response_util.ApiResponse;
import com.example.SpringMongoDB.Response_util.ResponseUtil;
import com.example.SpringMongoDB.dto.ReqDTO;
import com.example.SpringMongoDB.dto.ResDto;
import com.example.SpringMongoDB.enums.ResponseMessageEnum;
import com.example.SpringMongoDB.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class Controller {
@Autowired
private StudentService service;


    @PostMapping("/add")
    @Operation(summary = "Add a new student", description = "Create a new student record in MongoDB")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Student created successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<ApiResponse<ResDto>> addStudent(@RequestBody ReqDTO requestDTO) {
        ResDto saved = service.addStudent(requestDTO);
        return ResponseUtil.success(ResponseMessageEnum.STUDENT_CREATED_SUCCESSFULLY, saved);
    }


    @GetMapping("/listAll")
    @Operation(summary = "Get all students", description = "Retrieve all student records from MongoDB")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Student created successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<ApiResponse<List<ResDto>>> getAllStudents() {
        List<ResDto> students = service.getAllStudents();
        return ResponseUtil.success(ResponseMessageEnum.STUDENTS_FETCHED_SUCCESSFULLY, students);
    }


    @GetMapping("/{rno}")
    @Operation(summary = "Get student by Roll Number", description = "Retrieve a single student by roll number")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Student created successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<ApiResponse<ResDto>> getStudentByRno(@PathVariable Integer rno) {
        ResDto student = service.getStudentByRno(rno);
        return ResponseUtil.success(ResponseMessageEnum.STUDENT_FETCHED_SUCCESSFULLY, student);
    }


    @PutMapping("/{rno}")
    @Operation(summary = "Update a student", description = "Update an existing student record by roll number")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Student created successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<ApiResponse<ResDto>> updateStudent(@PathVariable Integer rno,@RequestBody ReqDTO requestDTO) {
        ResDto updated = service.updateStudent(rno, requestDTO);
        return ResponseUtil.success(ResponseMessageEnum.STUDENT_UPDATED_SUCCESSFULLY, updated);
    }


    @DeleteMapping("/{rno}")
    @Operation(summary = "Delete a student", description = "Delete a student record by roll number")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Student created successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input")
    })
    public ResponseEntity<ApiResponse<String>> deleteStudent(@PathVariable Integer rno) {
        service.deleteStudent(rno);
        return ResponseUtil.success(ResponseMessageEnum.STUDENT_DELETED_SUCCESSFULLY, null);
    }
}