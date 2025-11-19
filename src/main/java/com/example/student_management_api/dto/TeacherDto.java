package com.example.student_management_api.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherDto {
    private Long id;

    @NotNull(message = "Bu alan boş bırakılamaz")
    private String name;

    private List<StudentDto> students;

}

