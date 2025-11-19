package com.example.student_management_api.services;

import com.example.student_management_api.dto.TeacherDto;

import java.util.List;

public interface TeacherService {
    TeacherDto createTeacher(TeacherDto teacherDto);
    List<TeacherDto> getAll();
    List<TeacherDto> findByTeacherId(Long id);
    void deleteTeacher(Long id);
    TeacherDto updateTeacher(Long id,TeacherDto teacherDto);
}
