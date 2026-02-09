package com.example.SpringMongoDB.service;

import com.example.SpringMongoDB.Repository.StudentRepository;
import com.example.SpringMongoDB.Response_util.ResourceNotFoundException;
import com.example.SpringMongoDB.dto.Mapper;
import com.example.SpringMongoDB.dto.ReqDTO;
import com.example.SpringMongoDB.dto.ResDto;
import com.example.SpringMongoDB.enums.ResponseMessageEnum;
import com.example.SpringMongoDB.enums.StudentStatus;
import com.example.SpringMongoDB.model.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Slf4j
public class ServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private Mapper studentMapper;


    @Override
    public ResDto addStudent(ReqDTO requestDTO) {
     log.info("Adding new students with roll number: {}", requestDTO.getRno());

        validateStudentRequest(requestDTO);

        if(studentRepository.existsById(requestDTO.getRno())){
            log.error("Student already exists with roll number: {}", requestDTO.getRno());
            throw new IllegalArgumentException(ResponseMessageEnum.STUDENT_ALREADY_EXISTS.getMessage()
                    +"- Roll no:-" +requestDTO.getRno());
        }
        if (requestDTO.getStatus()==null){
            requestDTO.setStatus(StudentStatus.ACTIVE);
        }

        Student student=studentMapper.toEntity(requestDTO);
        Student saved = studentRepository.save(student);
        log.info("Student added successfully with roll number: {}", saved.getRno());
        return studentMapper.toResponseDTO(saved);
    }


    @Override
    public List<ResDto> getAllStudents() {
     log.info("Fetching all students from the database");
        List<Student> students = studentRepository.findAll();
        if (students.isEmpty()) {
            log.warn("No students found in the database");
            throw new IllegalStateException(ResponseMessageEnum.NO_STUDENTS_FOUND.getMessage());
        }
        log.info("Successfully fetched {} students", students.size());
        return studentMapper.toResponseDTOList(students);
    }


    @Override
    public ResDto getStudentByRno(Integer rno) {
        log.info("Fetching student with roll number: {}", rno);
        Student student = studentRepository.findById(rno)
                .orElseThrow(() -> {
                    log.error("Student not found with roll number: {}", rno);
                    return new IllegalStateException(ResponseMessageEnum.STUDENT_NOT_FOUND.getMessage()
                            + "- Roll no:-" + rno);
                });
        log.info("Successfully fetched student with roll number: {}", rno);
        return studentMapper.toResponseDTO(student);
    }


    @Override
    public ResDto updateStudent(Integer rno, ReqDTO requestDTO) {
        log.info("Updating student with roll number: {}", rno);
        Student existingStudent = studentRepository.findById(rno)
                .orElseThrow(() -> {
                    log.error("Student not found with roll number: {}", rno);
                    return new IllegalStateException(ResponseMessageEnum.STUDENT_NOT_FOUND.getMessage()
                            + "- Roll no:-" + rno);
                });
        studentMapper.updateEntityFromDTO(requestDTO, existingStudent);
        Student updatedStudent = studentRepository.save(existingStudent);
        log.info("Successfully updated student with roll number: {}", rno);
        return studentMapper.toResponseDTO(updatedStudent);
    }


    @Override
    public void deleteStudent(Integer rno) {
        log.info("Deleting student with roll number: {}", rno);

        // Check if student exists
        Student student = studentRepository.findById(rno)
                .orElseThrow(() -> {
                    log.error("Student not found for deletion with roll number: {}", rno);
                    return new ResourceNotFoundException(
                            ResponseMessageEnum.STUDENT_NOT_FOUND.getMessage()
                                    + " with rno: " + rno
                    );
                });

        // Delete from MongoDB
        studentRepository.delete(student);

        log.info("Student deleted successfully with roll number: {}", rno);
    }


    private void validateStudentRequest(ReqDTO requestDTO) {

        if (requestDTO.getRno() == null) {
            log.error("Validation failed: Roll number is required");
            throw new IllegalArgumentException(
                    ResponseMessageEnum.ROLL_NUMBER_REQUIRED.getMessage()
            );
        }

        if (requestDTO.getName() == null || requestDTO.getName().trim().isEmpty()) {
            log.error("Validation failed: Student name is required");
            throw new IllegalArgumentException(
                    ResponseMessageEnum.STUDENT_NAME_REQUIRED.getMessage()
            );
        }

        if (requestDTO.getGender() == null) {
            log.error("Validation failed: Gender is required");
            throw new IllegalArgumentException(
                    ResponseMessageEnum.GENDER_REQUIRED.getMessage()
            );
        }

        if (requestDTO.getDepartment() == null) {
            log.error("Validation failed: Department is required");
            throw new IllegalArgumentException(
                    ResponseMessageEnum.DEPARTMENT_REQUIRED.getMessage()
            );
        }

        log.info("Validation passed for student: {}", requestDTO.getName());
    }

}
