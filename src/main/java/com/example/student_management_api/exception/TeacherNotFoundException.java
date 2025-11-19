package com.example.student_management_api.exception;

public class TeacherNotFoundException extends RuntimeException{
    public TeacherNotFoundException(String message)
    {
        super(message);
    }
}

