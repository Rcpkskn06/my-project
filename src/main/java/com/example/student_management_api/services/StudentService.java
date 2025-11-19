package com.example.student_management_api.services;

import com.example.student_management_api.dto.StudentDto;
import com.example.student_management_api.dto.TeacherDto;

import java.util.List;

public interface StudentService {

    StudentDto addStudent(StudentDto dto);
    List<StudentDto> studentList();
    StudentDto getByStudentId(Long id);
    void deleteStudent(Long id);
    StudentDto updateStudent(Long id,StudentDto studentDto);
}
