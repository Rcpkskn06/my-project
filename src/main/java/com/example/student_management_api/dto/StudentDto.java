package com.example.student_management_api.dto;

import com.example.student_management_api.entity.Teacher;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDto {
    private Long id;

    @NotBlank(message = "Bu alan boş bırakılamaz")
    private String fullName;

    @NotBlank(message = "Bu alan boş bırakılamaz")
    private String classRoom;

    @NotNull(message = "Bu alan boş bırakılamaz")
    @Min(value = 0,message = "Grade en az 0 olabilir")
    @Max(value = 100,message = "Grade en fazla 100 olabilir")
    private int grade;

    private Long teacherId;
}

