package com.example.student_management_api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "student")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fullName")
    private String fullName;

    @Column(name = "classRoom")
    private String classRoom;

    @Column(name = "grade")
    private int grade;

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;
}

