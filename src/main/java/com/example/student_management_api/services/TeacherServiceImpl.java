package com.example.student_management_api.services;

import com.example.student_management_api.dto.StudentDto;
import com.example.student_management_api.dto.TeacherDto;
import com.example.student_management_api.entity.Teacher;
import com.example.student_management_api.exception.TeacherNotFoundException;
import com.example.student_management_api.repository.TeacherRepository;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Getter
public class TeacherServiceImpl implements TeacherService {
    private final TeacherRepository teacherRepository;

    @Autowired
    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    private Teacher mapToEntity(TeacherDto teacherDto)
    {
        return Teacher.builder()
                .name(teacherDto.getName())
                .build();
    }

    private TeacherDto mapToDto(Teacher teacher)
    {
        return TeacherDto.builder()
                .id(teacher.getId())
                .name(teacher.getName())
                .students(teacher.getStudents() == null ? new ArrayList<>():
                         teacher.getStudents().stream()
                                .map(student -> StudentDto.builder()
                                        .id(student.getId())
                                        .fullName(student.getFullName())
                                        .classRoom(student.getClassRoom())
                                        .grade(student.getGrade())
                                        .teacherId(student.getTeacher() != null ? student.getId() : null)
                                        .build())
                                 .collect(Collectors.toList())
                )
                .build();
    }

    @Override
    public TeacherDto createTeacher(TeacherDto teacherDto) {
        Teacher teacher = mapToEntity(teacherDto);
        teacherRepository.save(teacher);
        return mapToDto(teacher);
    }

    @Override
    public List<TeacherDto> getAll() {
        return teacherRepository.findAll()
                .stream().map(this::mapToDto)
                .toList();
    }

    @Override
    public List<TeacherDto> findByTeacherId(Long id) {
        return teacherRepository.findById(id)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public void deleteTeacher(Long id) {
        if (!teacherRepository.existsById(id))
        {
            throw new RuntimeException("Teacher is not found !");
        }
        teacherRepository.deleteById(id);
    }

    @Override
    public TeacherDto updateTeacher(Long id, TeacherDto teacherDto) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new TeacherNotFoundException("Teacher with id : " + id + "not found ! "));
        teacher.setName(teacherDto.getName());
        Teacher update = teacherRepository.save(teacher);
        return mapToDto(update);
    }
}

