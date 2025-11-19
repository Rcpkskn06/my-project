package com.example.student_management_api.services;

import com.example.student_management_api.dto.StudentDto;
import com.example.student_management_api.dto.TeacherDto;
import com.example.student_management_api.entity.Student;
import com.example.student_management_api.entity.Teacher;
import com.example.student_management_api.exception.StudentNotFoundException;
import com.example.student_management_api.exception.TeacherNotFoundException;
import com.example.student_management_api.repository.StudentRepository;
import com.example.student_management_api.repository.TeacherRepository;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Getter
@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository, TeacherRepository teacherRepository) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
    }

    private Student mapToEntity(StudentDto studentDto)
    {
        return Student.builder()
                .fullName(studentDto.getFullName())
                .classRoom(studentDto.getClassRoom())
                .grade(studentDto.getGrade())
                .build();
    }

    private StudentDto mapToDto(Student student)
    {
        return StudentDto.builder()
                .id(student.getId())
                .fullName(student.getFullName())
                .classRoom(student.getClassRoom())
                .grade(student.getGrade())
                .teacherId(student.getTeacher().getId())
                .build();
    }


    @Override
    public StudentDto addStudent(StudentDto dto) {
        Teacher teacher = teacherRepository.findById(dto.getTeacherId()).orElseThrow(() -> new RuntimeException("Teacher not found"));
        Student student = mapToEntity(dto);
        student.setTeacher(teacher);
        studentRepository.save(student);
        return mapToDto(student);
    }

    @Override
    public List<StudentDto> studentList() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }



    @Override
    public StudentDto getByStudentId(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student with id : "  + id + "not found !"));
        return mapToDto(student);
    }



    @Override
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id))
        {
            throw new RuntimeException("Student is not found !");
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, StudentDto studentDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student with id : " + id + "not found ! "));
        student.setFullName(studentDto.getFullName());
        student.setClassRoom(studentDto.getClassRoom());
        student.setGrade(studentDto.getGrade());

        Student update = studentRepository.save(student);
        return mapToDto(update);
    }
}

