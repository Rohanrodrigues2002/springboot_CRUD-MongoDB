package com.example.SpringMongoDB.service;

import com.example.SpringMongoDB.dto.ReqDTO;
import com.example.SpringMongoDB.dto.ResDto;

import java.util.List;

public interface StudentService {
    void deleteStudent(Integer rno);

    ResDto updateStudent(Integer rno, ReqDTO requestDTO);

    ResDto getStudentByRno(Integer rno);

    List<ResDto> getAllStudents();
    ResDto addStudent(ReqDTO requestDTO);
}
