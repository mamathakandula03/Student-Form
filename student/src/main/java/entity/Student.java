package com.example.studentservice.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "students")
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;

    private String fatherName;

    private String motherName;

    private String email;

    private String dob;

    private String gender;

    private String bloodGroup;

    private String course;

    private String department;

    private String address;
}