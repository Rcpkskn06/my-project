package com.example.student_management_api.controller;

import com.example.student_management_api.exception.StudentNotFoundException;
import com.example.student_management_api.exception.TeacherNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<Map<String,String>> NotFoundException(StudentNotFoundException exception)
    {
        Map<String,String> error = new HashMap<>();
        error.put("error", exception.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TeacherNotFoundException.class)
    public ResponseEntity<Map<String,String>> TeacherNotFoundException(TeacherNotFoundException exception)
    {
        Map<String,String> error = new HashMap<>();
        error.put("error", exception.getMessage());
        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }


}
