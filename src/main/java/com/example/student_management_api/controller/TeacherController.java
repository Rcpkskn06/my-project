package com.example.student_management_api.controller;

import com.example.student_management_api.dto.TeacherDto;
import com.example.student_management_api.services.TeacherService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Getter
@RestController
@RequestMapping(path = "/api/teachers")
public class TeacherController {
    private final TeacherService teacherService;

    @Autowired
    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping(path = "/save")
    public ResponseEntity<TeacherDto> createTeacher(@Valid @RequestBody TeacherDto teacherDto)
    {
        return new ResponseEntity<>(teacherService.createTeacher(teacherDto), HttpStatus.CREATED);
    }

    @GetMapping(path = "/list")
    public ResponseEntity<List<TeacherDto>> getAll()
    {
        return ResponseEntity.ok(teacherService.getAll());
    }

    @GetMapping(path = "/teacherId/{id}")
    public ResponseEntity<List<TeacherDto>> getByTeacherId(@PathVariable(name = "id") Long id)
    {
        return ResponseEntity.ok(teacherService.findByTeacherId(id));
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteTeacher(@PathVariable(name = "id") Long id)
    {
        teacherService.deleteTeacher(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<TeacherDto> updateTeacher(@PathVariable(name = "id") Long id,@Valid @RequestBody TeacherDto teacherDto)
    {
        return ResponseEntity.ok(teacherService.updateTeacher(id, teacherDto));
    }
}

