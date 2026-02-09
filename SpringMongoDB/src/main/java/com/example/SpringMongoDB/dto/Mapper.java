package com.example.SpringMongoDB.dto;
import com.example.SpringMongoDB.model.Student;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class Mapper {

    public Student toEntity(ReqDTO dto) {
        Student student = new Student();
        student.setRno(dto.getRno());
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setAddress(dto.getAddress());
        student.setPhone(dto.getPhone());
        student.setGender(dto.getGender());
        student.setDepartment(dto.getDepartment());
        student.setStatus(dto.getStatus());
        student.setBloodGroup(dto.getBloodGroup());
        student.setYear(dto.getYear());
        return student;
    }

    // Entity → ResponseDTO (with display names)
    public ResDto toResponseDTO(Student student) {
        return ResDto.builder()
                .rno(student.getRno())
                .name(student.getName())
                .email(student.getEmail())
                .address(student.getAddress())
                .phone(student.getPhone())
                .gender(student.getGender() != null
                        ? student.getGender().getDisplayName() : null)
                .department(student.getDepartment() != null
                        ? student.getDepartment().getFullName() : null)
                .status(student.getStatus() != null
                        ? student.getStatus().getDisplayName() : null)
                .bloodGroup(student.getBloodGroup() != null
                        ? student.getBloodGroup().getDisplayName() : null)
                .year(student.getYear())
                .build();
    }

    // List<Entity> → List<ResponseDTO>
    public List<ResDto> toResponseDTOList(List<Student> students) {
        return students.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    // Update Entity from RequestDTO
    public void updateEntityFromDTO(ReqDTO dto, Student student) {
        if (dto.getName() != null) student.setName(dto.getName());
        if (dto.getEmail() != null) student.setEmail(dto.getEmail());
        if (dto.getAddress() != null) student.setAddress(dto.getAddress());
        if (dto.getPhone() != null) student.setPhone(dto.getPhone());
        if (dto.getGender() != null) student.setGender(dto.getGender());
        if (dto.getDepartment() != null) student.setDepartment(dto.getDepartment());
        if (dto.getStatus() != null) student.setStatus(dto.getStatus());
        if (dto.getBloodGroup() != null) student.setBloodGroup(dto.getBloodGroup());
        if (dto.getYear() != null) student.setYear(dto.getYear());
    }
}