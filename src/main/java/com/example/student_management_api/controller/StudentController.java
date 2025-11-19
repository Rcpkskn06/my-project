package com.example.student_management_api.controller;

import com.example.student_management_api.dto.StudentDto;
import com.example.student_management_api.dto.TeacherDto;
import com.example.student_management_api.entity.Teacher;
import com.example.student_management_api.services.StudentService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Getter
@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping(path = "/add")
    public ResponseEntity<StudentDto> addStudent(@Valid @RequestBody StudentDto teacherDto)
    {
        return new ResponseEntity<>(studentService.addStudent(teacherDto),HttpStatus.CREATED);
    }

    @GetMapping(path = "/list")
    public ResponseEntity<List<StudentDto>> getAll()
    {
        return ResponseEntity.ok(studentService.studentList());
    }

    @GetMapping(path = "/studentId/{id}")
    public ResponseEntity<StudentDto> getByStudentId(@PathVariable(name = "id") Long id)
    {
        return ResponseEntity.ok(studentService.getByStudentId(id));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable(name = "id") Long id)
    {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable(name = "id") Long id,@Valid @RequestBody StudentDto studentDto)
    {
        return ResponseEntity.ok(studentService.updateStudent(id, studentDto));
    }
}

